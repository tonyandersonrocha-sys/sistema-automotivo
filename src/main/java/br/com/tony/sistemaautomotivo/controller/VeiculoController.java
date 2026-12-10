package br.com.tony.sistemaautomotivo.controller;

import br.com.tony.sistemaautomotivo.model.Modelo;
import br.com.tony.sistemaautomotivo.model.StatusVeiculo;
import br.com.tony.sistemaautomotivo.model.Veiculo;
import br.com.tony.sistemaautomotivo.repository.ModeloRepository;
import br.com.tony.sistemaautomotivo.repository.VeiculoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {
    private final VeiculoRepository veiculos;
    private final ModeloRepository modelos;

    public VeiculoController(VeiculoRepository veiculos, ModeloRepository modelos) {
        this.veiculos = veiculos;
        this.modelos = modelos;
    }

    @GetMapping
    public List<Veiculo> listar(
        @RequestParam(required = false) Long marcaId,
        @RequestParam(required = false) Long modeloId,
        @RequestParam(required = false) Integer ano,
        @RequestParam(required = false) StatusVeiculo status,
        @RequestParam(required = false) BigDecimal precoMin,
        @RequestParam(required = false) BigDecimal precoMax
    ) {
        return veiculos.filtrar(marcaId, modeloId, ano, status, precoMin, precoMax);
    }

    @GetMapping("/{id}")
    public Veiculo buscar(@PathVariable Long id) {
        return veiculos.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Veículo não encontrado."));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Veiculo cadastrar(@Valid @RequestBody Veiculo dados) {
        Modelo modelo = modelos.findById(dados.getModelo().getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Modelo não encontrado."));
        dados.setId(null);
        dados.setModelo(modelo);
        return veiculos.save(dados);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @Valid @RequestBody Veiculo dados) {
        Veiculo atual = veiculos.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Veículo não encontrado."));
        Modelo modelo = modelos.findById(dados.getModelo().getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Modelo não encontrado."));
        atual.setModelo(modelo);
        atual.setAnoFabricacao(dados.getAnoFabricacao());
        atual.setCor(dados.getCor());
        atual.setPreco(dados.getPreco());
        atual.setQuilometragem(dados.getQuilometragem());
        atual.setStatus(dados.getStatus());
        return veiculos.save(atual);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        if (!veiculos.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Veículo não encontrado.");
        }
        veiculos.deleteById(id);
    }
}
