package com.example.orderservice.dto;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

public class PedidoRequest {
    @NotNull(message = "A lista de itens não pode ser nula")
    private List<@Valid ItemPedidoRequest> itens;
    
    // Getters e Setters
    public List<ItemPedidoRequest> getItens() { return itens; }
    public void setItens(List<ItemPedidoRequest> itens) { this.itens = itens; }
}