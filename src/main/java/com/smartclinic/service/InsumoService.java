package com.smartclinic.service;

import com.smartclinic.dto.*;
import com.smartclinic.model.Insumo;
import java.util.List;

public interface InsumoService {
    Insumo create(InsumoCreateDTO dto);
    List<Insumo> findAll();
    Insumo findById(Long id);
    Insumo update(Long id, InsumoUpdateDTO dto);
    void delete(Long id);
    List<Insumo> findBelowMinimum();
    List<Insumo> findExpiringWithinDays(int days);
    List<Insumo> findByCategory(String categoria);
    List<Insumo> findBySupplier(String fornecedor);
    List<Insumo> getAll();
}
