package br.com.tony.sistemaautomotivo.repository;

import br.com.tony.sistemaautomotivo.model.StatusVeiculo;
import br.com.tony.sistemaautomotivo.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
    @Query("""
        SELECT v FROM Veiculo v
        WHERE (:marcaId IS NULL OR v.modelo.marca.id = :marcaId)
          AND (:modeloId IS NULL OR v.modelo.id = :modeloId)
          AND (:ano IS NULL OR v.anoFabricacao = :ano)
          AND (:status IS NULL OR v.status = :status)
          AND (:precoMin IS NULL OR v.preco >= :precoMin)
          AND (:precoMax IS NULL OR v.preco <= :precoMax)
        ORDER BY v.id DESC
        """)
    List<Veiculo> filtrar(
        @Param("marcaId") Long marcaId,
        @Param("modeloId") Long modeloId,
        @Param("ano") Integer ano,
        @Param("status") StatusVeiculo status,
        @Param("precoMin") BigDecimal precoMin,
        @Param("precoMax") BigDecimal precoMax
    );
}
