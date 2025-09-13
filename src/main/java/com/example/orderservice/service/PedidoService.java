package com.example.orderservice.service;

import com.example.orderservice.dto.PedidoRequest;
import com.example.orderservice.dto.PedidoResponse;
import com.example.orderservice.model.StatusPedido;

import java.util.List;

public interface PedidoService {
    PedidoResponse criarPedido(PedidoRequest request);
    List<PedidoResponse> listarTodos();
    PedidoResponse buscarPorId(Long id);
    PedidoResponse atualizarStatus(Long id, StatusPedido status);
    PedidoResponse cancelarPedido(Long id);
    PedidoResponse adicionarItem(Long id, PedidoRequest request);
    void deletarPedido(Long id);
}

