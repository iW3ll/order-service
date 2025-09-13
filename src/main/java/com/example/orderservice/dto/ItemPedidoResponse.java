package com.example.orderservice.dto;

import java.math.BigDecimal;

public class ItemPedidoResponse {
    private Long id;
    private String produtoId;
    private String nomeProduto;
    private Integer quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal subTotal;
    
    // Construtor
    public ItemPedidoResponse(Long id, String produtoId, String nomeProduto, 
                             Integer quantidade, BigDecimal precoUnitario, BigDecimal subTotal) {
        this.id = id;
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.subTotal = subTotal;
    }
    
    // Getters
    public Long getId() { return id; }
    public String getProdutoId() { return produtoId; }
    public String getNomeProduto() { return nomeProduto; }
    public Integer getQuantidade() { return quantidade; }
    public BigDecimal getPrecoUnitario() { return precoUnitario; }
    public BigDecimal getSubTotal() { return subTotal; }
}