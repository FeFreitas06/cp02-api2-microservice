package br.com.fiap.cpmicroservice2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.fiap.cpmicroservice2.model.Mercado;

@Repository
public interface MercadoRepository extends JpaRepository<Mercado, Long> {

}