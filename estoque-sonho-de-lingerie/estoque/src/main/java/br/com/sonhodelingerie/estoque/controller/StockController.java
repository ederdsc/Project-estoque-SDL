package br.com.sonhodelingerie.estoque.controller;

import br.com.sonhodelingerie.estoque.DTO.StockUpdateDTO;
import br.com.sonhodelingerie.estoque.model.Stock;
import br.com.sonhodelingerie.estoque.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/estoque")
public class StockController {
	
	@Autowired
	private StockService stockService;
	
	@PutMapping({"/adicionar/{productId}"})
	public ResponseEntity<Stock> adicionarEstoque(@PathVariable Long productId, @RequestBody StockUpdateDTO dto){
		Stock estoqueAtualizado = stockService.adicionarEstoque(productId, dto.getQuantity());
		return ResponseEntity.ok(estoqueAtualizado);
	}
	
	@PutMapping("/dar-baixa/{productId}")
    public ResponseEntity<Stock> darBaixaEstoque(@PathVariable Long productId, @RequestBody StockUpdateDTO dto) {
        try {
            Stock estoqueAtualizado = stockService.darBaixaEstoque(productId, dto.getQuantity());
            return ResponseEntity.ok(estoqueAtualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null); // Simplificado, ideal é um handler de exceções
        }
    }

}
