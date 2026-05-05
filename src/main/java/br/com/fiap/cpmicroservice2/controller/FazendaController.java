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

import br.com.fiap.cpmicroservice2.model.Fazenda;
import br.com.fiap.cpmicroservice2.repository.FazendaRepository;

@RestController
@RequestMapping("api/${api.version}/fazenda")
public class FazendaController {
    
    @Autowired
    private FazendaRepository repository;

    @PostMapping
    public ResponseEntity<Fazenda> create(@RequestBody Fazenda fazenda) {         
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(fazenda));
    }

    @GetMapping("/{id}")    
    public ResponseEntity<Fazenda> findById(@PathVariable Long id) { 
        return repository
                .findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());        
    }

    @GetMapping    
    public ResponseEntity<List<Fazenda>> findAll() {        
        return ResponseEntity.ok(repository.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fazenda> update(@PathVariable Long id, 
                                @RequestBody Fazenda fazenda) {

        Optional<Fazenda> optFazenda = repository.findById(id);

        if (optFazenda.isPresent()) {
            fazenda.setId(id);
            Fazenda fazendaAlterado = repository.save(fazenda);
            return ResponseEntity.ok(fazendaAlterado);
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
