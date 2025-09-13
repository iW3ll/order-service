package com.example.orderservice.service;

import com.example.orderservice.dto.*;
import com.example.orderservice.model.ItemPedido;
import com.example.orderservice.model.Pedido;
import com.example.orderservice.model.StatusPedido;
import com.example.orderservice.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Override
    @Transactional
    public PedidoResponse criarPedido(PedidoRequest request) {
        Pedido pedido = new Pedido();
        pedido.setNumeroPedido(UUID.randomUUID().toString());
        
        // Adicionar itens ao pedido
        for (ItemPedidoRequest itemRequest : request.getItens()) {
            ItemPedido item = new ItemPedido();
            item.setProdutoId(itemRequest.getProdutoId());
            item.setNomeProduto(itemRequest.getNomeProduto());
            item.setQuantidade(itemRequest.getQuantidade());
            item.setPrecoUnitario(itemRequest.getPrecoUnitario());
            pedido.adicionarItem(item);
        }
        
        pedido = pedidoRepository.save(pedido);
        return convertToResponse(pedido);
    }

    @Override
    public List<PedidoResponse> listarTodos() {
        return pedidoRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PedidoResponse buscarPorId(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        return convertToResponse(pedido);
    }

    @Override
    @Transactional
    public PedidoResponse atualizarStatus(Long id, StatusPedido status) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        
        // Validar transição de status
        if (pedido.getStatus() == StatusPedido.CANCELADO) {
            throw new RuntimeException("Pedido cancelado não pode ter status alterado");
        }
        if (pedido.getStatus() == StatusPedido.ENTREGUE) {
            throw new RuntimeException("Pedido entregue não pode ter status alterado");
        }
        
        pedido.setStatus(status);
        pedido = pedidoRepository.save(pedido);
        return convertToResponse(pedido);
    }

    @Override
    @Transactional
    public PedidoResponse cancelarPedido(Long id) {
        return atualizarStatus(id, StatusPedido.CANCELADO);
    }

    @Override
    @Transactional
    public PedidoResponse adicionarItem(Long id, PedidoRequest request) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        
        // Validar se o pedido pode ser alterado
        if (pedido.getStatus() != StatusPedido.PENDENTE) {
            throw new RuntimeException("Só é possível adicionar itens a pedidos pendentes");
        }
        
        // Adicionar novos itens
        for (ItemPedidoRequest itemRequest : request.getItens()) {
            ItemPedido item = new ItemPedido();
            item.setProdutoId(itemRequest.getProdutoId());
            item.setNomeProduto(itemRequest.getNomeProduto());
            item.setQuantidade(itemRequest.getQuantidade());
            item.setPrecoUnitario(itemRequest.getPrecoUnitario());
            pedido.adicionarItem(item);
        }
        
        pedido = pedidoRepository.save(pedido);
        return convertToResponse(pedido);
    }
    
    @Override
    @Transactional
    public void deletarPedido(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedidoRepository.delete(pedido);
    }
    
    private PedidoResponse convertToResponse(Pedido pedido) {
        List<ItemPedidoResponse> itensResponse = pedido.getItens().stream()
                .map(item -> new ItemPedidoResponse(
                        item.getId(),
                        item.getProdutoId(),
                        item.getNomeProduto(),
                        item.getQuantidade(),
                        item.getPrecoUnitario(),
                        item.getSubTotal()))
                .collect(Collectors.toList());
        
        return new PedidoResponse(
                pedido.getId(),
                pedido.getNumeroPedido(),
                pedido.getDataCriacao(),
                pedido.getStatus().toString(),
                pedido.getValorTotal(),
                itensResponse);
    }  
}