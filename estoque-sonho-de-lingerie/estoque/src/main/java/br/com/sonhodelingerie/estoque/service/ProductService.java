package br.com.sonhodelingerie.estoque.service;

import br.com.sonhodelingerie.estoque.model.Stock;
import br.com.sonhodelingerie.estoque.model.Product;
import br.com.sonhodelingerie.estoque.repository.StockRepository;
import br.com.sonhodelingerie.estoque.repository.ProductRepository;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
@Autowired
private ProductRepository productRepository;

@Autowired
private StockRepository stockRepository;

public List<Product> listarTodos(){
	return productRepository.findAll();
}

@Transactional
public Product criarProduto(Product product) {
	  // 1. Salva o novo produto
    Product novoProduto = productRepository.save(product);

    // 2. Cria uma entrada de estoque para o novo produto com quantidade zero
    Stock novoEstoque = new Stock();
    novoEstoque.setProduct(novoProduto);
    novoEstoque.setQuantity(0);
    stockRepository.save(novoEstoque);

    return novoProduto;
}
}
