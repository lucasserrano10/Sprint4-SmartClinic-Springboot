package com.smartclinic.repository;

import com.smartclinic.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface InsumoRepository extends JpaRepository<Insumo, Long> {
    List<Insumo> findByQuantidadeLessThan(Integer quantidadeMinima);

    @Query("SELECT i FROM Insumo i WHERE i.dataValidade <= :data")
    List<Insumo> findByDataValidadeLessThanEqual(LocalDate data);

    List<Insumo> findByCategoria(String categoria);

    List<Insumo> findByFornecedor(String fornecedor);
}
