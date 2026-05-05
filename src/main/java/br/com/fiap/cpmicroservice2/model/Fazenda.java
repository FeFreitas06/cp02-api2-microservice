package br.com.fiap.cpmicroservice2.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fazenda")
public class Fazenda {
    @Id
    private Long id;
    @Column(name = "nome_fazenda", length = 100, nullable = false, columnDefinition = "char(100)")
    private String nome;

@Column(name = "local_fazenda")
    private String local;
    
@Column(name = "animal_fazenda")
private String animal;

@Column(name = "valor_fazenda")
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

public String getAnimal() {
    return animal;
}

public void setAnimal(String animal) {
    this.animal = animal;
}

public BigDecimal getValor() {
    return valor;
}

public void setValor(BigDecimal valor) {
    this.valor = valor;
}


  
   
 


 
}
