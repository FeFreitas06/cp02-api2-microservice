package br.com.fiap.cpmicroservice2.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mercado")
public class Mercado {
    @Id
    private Long id;
    @Column(name = "nome_mercado", length = 100, nullable = false, columnDefinition = "char(100)")
    private String nome;

   @Column(name = "local_mercado")
    private String local;
    
@Column(name = "produto_mercado")
private String produto;

@Column(name = "valor_mercado")
private BigDecimal valor;

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}

public String getLocal() {
    return local;
}

public void setLocal(String local) {
    this.local = local;
}

public String getProduto() {
    return produto;
}

public void setProduto(String produto) {
    this.produto = produto;
}

public BigDecimal getValor() {
    return valor;
}

public void setValor(BigDecimal valor) {
    this.valor = valor;
}










}
