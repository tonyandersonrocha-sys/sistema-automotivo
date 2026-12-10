package br.com.tony.sistemaautomotivo.controller;

import br.com.tony.sistemaautomotivo.model.Marca;
import br.com.tony.sistemaautomotivo.model.Modelo;
import br.com.tony.sistemaautomotivo.repository.MarcaRepository;
import br.com.tony.sistemaautomotivo.repository.ModeloRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/modelos")
public class ModeloController {
    private final ModeloRepository modelos;
    private final MarcaRepository marcas;

    public ModeloController(ModeloRepository modelos, MarcaRepository marcas) {
        this.modelos = modelos;
        this.marcas = marcas;
    }

    @GetMapping
    public List<Modelo> listar(@RequestParam(required = false) Long marcaId) {
        return marcaId == null ? modelos.findAll() : modelos.findByMarcaId(marcaId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Modelo cadastrar(@Valid @RequestBody Modelo dados) {
        Marca marca = marcas.findById(dados.getMarca().getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marca não encontrada."));
        dados.setId(null);
        dados.setMarca(marca);
        return modelos.save(dados);
    }

    @PutMapping("/{id}")
    public Modelo atualizar(@PathVariable Long id, @Valid @RequestBody Modelo dados) {
        Modelo modelo = modelos.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Modelo não encontrado."));
        Marca marca = marcas.findById(dados.getMarca().getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marca não encontrada."));
        modelo.setNome(dados.getNome());
        modelo.setMarca(marca);
        return modelos.save(modelo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        if (!modelos.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Modelo não encontrado.");
        }
        try {
            modelos.deleteById(id);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é possível excluir um modelo que possui veículos vinculados.");
        }
    }
}
