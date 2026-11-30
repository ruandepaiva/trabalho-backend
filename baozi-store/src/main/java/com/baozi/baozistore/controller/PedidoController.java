package com.baozi.baozistore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozi.baozistore.model.Pedido;
import com.baozi.baozistore.repository.PedidoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	@Autowired
	private PedidoRepository pedidoRepository;

	@PostMapping
	public Pedido criar(@RequestBody Pedido pedido) {
		return pedidoRepository.save(pedido);
	}

	@GetMapping(path={"/{id}"})
	public ResponseEntity<?> consultarPorId(@PathVariable Long id) {
		return pedidoRepository.findById(id)
				.map(pedido -> ResponseEntity.ok().body(pedido))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@GetMapping
	public List<Pedido> listarTodos() {
		return pedidoRepository.findAll();
	}

	@DeleteMapping(path= {"/{id}"})
	public ResponseEntity<?> apagar(@PathVariable Long id) {
		return pedidoRepository.findById(id)
				.map(pedido -> {
					pedidoRepository.deleteById(id);
					return ResponseEntity.ok().build();
				}).orElse(ResponseEntity.notFound().build());
	}

}
