package br.com.fiap.cpmicroservice2.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.cpmicroservice2.model.Mercado;
import br.com.fiap.cpmicroservice2.repository.MercadoRepository;

@RestController
@RequestMapping("api/${api.version}/mercado")
public class MercadoController {
    
    @Autowired
    private MercadoRepository repository;

    @PostMapping
    public ResponseEntity<Mercado> create(@RequestBody Mercado Mercado) {         
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(Mercado));
    }

    @GetMapping("/{id}")    
    public ResponseEntity<Mercado> findById(@PathVariable Long id) { 
        return repository
                .findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());        
    }

    @GetMapping    
    public ResponseEntity<List<Mercado>> findAll() {        
        return ResponseEntity.ok(repository.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mercado> update(@PathVariable Long id, 
                                @RequestBody Mercado mercado) {

        Optional<Mercado> optMercado = repository.findById(id);

        if (optMercado.isPresent()) {
            mercado.setId(id);
            Mercado mercadoAlterado = repository.save(mercado);
            return ResponseEntity.ok(mercadoAlterado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) { 
        repository.deleteById(id);
        return ResponseEntity.noContent().build();     
    }

}
