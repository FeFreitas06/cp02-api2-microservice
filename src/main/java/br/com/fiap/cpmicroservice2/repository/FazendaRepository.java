package br.com.fiap.cpmicroservice2.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.fiap.cpmicroservice2.model.Fazenda;

@Repository
public interface FazendaRepository extends JpaRepository<Fazenda, Long> {

   
}


