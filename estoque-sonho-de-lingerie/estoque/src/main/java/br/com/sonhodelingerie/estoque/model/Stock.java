package br.com.sonhodelingerie.estoque.model;

import jakarta.persistence.*;

@Entity

public class Stock {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne // Um item de estoque está relacionado a um único produto
    @JoinColumn(name = "produto_id", referencedColumnName = "id", nullable = false, unique = true)
	private Product product;
	
    @Column(nullable = false)
	private Integer quantity;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
    
    
}
