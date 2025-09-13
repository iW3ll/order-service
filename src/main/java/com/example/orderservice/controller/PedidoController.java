package com.example.orderservice.controller;

import com.example.orderservice.dto.PedidoRequest;
import com.example.orderservice.dto.PedidoResponse;
import com.example.orderservice.model.StatusPedido;
import com.example.orderservice.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoResponse> criarPedido(@RequestBody @Valid PedidoRequest request) {
        PedidoResponse response = pedidoService.criarPedido(request);
        
        // Adicionar links HATEOAS
        Link selfLink = linkTo(methodOn(PedidoController.class).buscarPedido(response.getId())).withSelfRel();
        Link cancelarLink = linkTo(methodOn(PedidoController.class).cancelarPedido(response.getId())).withRel("cancelar");
        Link statusLink = linkTo(methodOn(PedidoController.class).atualizarStatus(response.getId(), null)).withRel("atualizarStatus");
        
        response.add(selfLink, cancelarLink, statusLink);
        
        return ResponseEntity.created(URI.create(selfLink.getHref())).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listarPedidos() {
        List<PedidoResponse> responses = pedidoService.listarTodos();
        
        // Adicionar links HATEOAS a cada resposta
        responses.forEach(response -> {
            Link selfLink = linkTo(methodOn(PedidoController.class).buscarPedido(response.getId())).withSelfRel();
            response.add(selfLink);
        });
        
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> buscarPedido(@PathVariable Long id) {
        PedidoResponse response = pedidoService.buscarPorId(id);
        
        // Adicionar links HATEOAS
        Link selfLink = linkTo(methodOn(PedidoController.class).buscarPedido(id)).withSelfRel();
        Link cancelarLink = linkTo(methodOn(PedidoController.class).cancelarPedido(id)).withRel("cancelar");
        Link statusLink = linkTo(methodOn(PedidoController.class).atualizarStatus(id, null)).withRel("atualizarStatus");
        
        response.add(selfLink, cancelarLink, statusLink);
        
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<PedidoResponse> atualizarStatus(@PathVariable Long id, @RequestParam String status) {
        StatusPedido statusPedido;
        try {
            statusPedido = StatusPedido.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
        
        PedidoResponse response = pedidoService.atualizarStatus(id, statusPedido);
        
        // Adicionar links HATEOAS
        Link selfLink = linkTo(methodOn(PedidoController.class).buscarPedido(id)).withSelfRel();
        response.add(selfLink);
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<PedidoResponse> cancelarPedido(@PathVariable Long id) {
        PedidoResponse response = pedidoService.cancelarPedido(id);
        
        // Adicionar links HATEOAS
        Link selfLink = linkTo(methodOn(PedidoController.class).buscarPedido(id)).withSelfRel();
        response.add(selfLink);
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/itens")
    public ResponseEntity<PedidoResponse> adicionarItem(@PathVariable Long id, @RequestBody @Valid PedidoRequest request) {
        PedidoResponse response = pedidoService.adicionarItem(id, request);
        
        // Adicionar links HATEOAS
        Link selfLink = linkTo(methodOn(PedidoController.class).buscarPedido(id)).withSelfRel();
        response.add(selfLink);
        
        return ResponseEntity.ok(response);
    }
}