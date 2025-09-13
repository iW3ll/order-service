package com.example.orderservice.dto;

import org.springframework.hateoas.RepresentationModel;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class PedidoResponse extends RepresentationModel<PedidoResponse> {
    private Long id;
    private String numeroPedido;
    private LocalDateTime dataCriacao;
    private String status;
    private BigDecimal valorTotal;
    private List<ItemPedidoResponse> itens;
    
    // Construtor
    public PedidoResponse(Long id, String numeroPedido, LocalDateTime dataCriacao, 
                         String status, BigDecimal valorTotal, List<ItemPedidoResponse> itens) {
        this.id = id;
        this.numeroPedido = numeroPedido;
        this.dataCriacao = dataCriacao;
        this.status = status;
        this.valorTotal = valorTotal;
        this.itens = itens;
    }
    
    // Getters
    public Long getId() { return id; }
    public String getNumeroPedido() { return numeroPedido; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public String getStatus() { return status; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public List<ItemPedidoResponse> getItens() { return itens; }
}