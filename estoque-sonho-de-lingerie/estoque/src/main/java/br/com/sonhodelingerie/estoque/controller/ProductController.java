package br.com.sonhodelingerie.estoque.controller;

import br.com.sonhodelingerie.estoque.model.Product;
import br.com.sonhodelingerie.estoque.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos") // Define o prefixo da URL para todos os métodos deste controller

public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	 @GetMapping
	    public List<Product> listarTodosProdutos() {
	        return productService.listarTodos();
	    }
	 
	 @PostMapping
	    public ResponseEntity<Product> criarProduto(@RequestBody Product produto) {
	        Product novoProduto = productService.criarProduto(produto);
	        return new ResponseEntity<>(novoProduto, HttpStatus.CREATED);
	    }
}
