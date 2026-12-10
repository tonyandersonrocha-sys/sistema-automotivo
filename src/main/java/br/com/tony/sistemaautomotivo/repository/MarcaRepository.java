package br.com.tony.sistemaautomotivo.repository;

import br.com.tony.sistemaautomotivo.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
    boolean existsByNomeIgnoreCase(String nome);
}
