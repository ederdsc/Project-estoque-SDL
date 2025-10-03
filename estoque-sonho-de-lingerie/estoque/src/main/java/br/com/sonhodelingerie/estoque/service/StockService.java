package br.com.sonhodelingerie.estoque.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.sonhodelingerie.estoque.model.Stock;
import br.com.sonhodelingerie.estoque.repository.StockRepository;
import jakarta.transaction.Transactional;

@Service
public class StockService {
	
	@Autowired
	private StockRepository stockRepository;
	
	@Transactional
	public Stock adicionarEstoque(Long productId, int quantidadeParaAdicionar) {
	    Stock estoque = stockRepository.findByProductId(productId)
	            .orElseThrow(() -> new RuntimeException("Estoque não encontrado para o produto ID: " + productId));

	    estoque.setQuantity(estoque.getQuantity() + quantidadeParaAdicionar);
	    return stockRepository.save(estoque);
	}
	
	@Transactional
	public Stock darBaixaEstoque(Long productId, int quantidadeParaRemover) {
	    Stock estoque = stockRepository.findByProductId(productId)
	            .orElseThrow(() -> new RuntimeException("Estoque não encontrado para o produto ID: " + productId));

	    if (estoque.getQuantity() < quantidadeParaRemover) {
	        throw new RuntimeException("Quantidade em estoque insuficiente.");
	    }
	    estoque.setQuantity(estoque.getQuantity() - quantidadeParaRemover);
	    return stockRepository.save(estoque);
	}
}
