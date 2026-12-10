package br.com.tony.sistemaautomotivo.controller;

import br.com.tony.sistemaautomotivo.model.Marca;
import br.com.tony.sistemaautomotivo.repository.MarcaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {
    private final MarcaRepository repository;

    public MarcaController(MarcaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Marca> listar() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Marca cadastrar(@Valid @RequestBody Marca marca) {
        if (repository.existsByNomeIgnoreCase(marca.getNome())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Essa marca já está cadastrada.");
        }
        marca.setId(null);
        return repository.save(marca);
    }

    @PutMapping("/{id}")
    public Marca atualizar(@PathVariable Long id, @Valid @RequestBody Marca dados) {
        Marca marca = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marca não encontrada."));
        marca.setNome(dados.getNome());
        return repository.save(marca);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Marca não encontrada.");
        }
        try {
            repository.deleteById(id);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é possível excluir uma marca que possui modelos vinculados.");
        }
    }
}
