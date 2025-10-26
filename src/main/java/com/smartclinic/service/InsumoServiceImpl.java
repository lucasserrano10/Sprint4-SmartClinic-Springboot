package com.smartclinic.service;

import com.smartclinic.dto.*;
import com.smartclinic.exception.ResourceNotFoundException;
import com.smartclinic.model.Insumo;
import com.smartclinic.repository.InsumoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class InsumoServiceImpl implements InsumoService {

    private final InsumoRepository repository;

    public InsumoServiceImpl(InsumoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Insumo create(@Valid InsumoCreateDTO dto) {
        if (dto.getQuantidade() < 0) throw new IllegalArgumentException("Quantidade não pode ser negativa");
        if (dto.getQuantidadeMinima() < 0) throw new IllegalArgumentException("Quantidade mínima não pode ser negativa");

        Insumo insumo = new Insumo(
            dto.getNome(),
            dto.getQuantidade(),
            dto.getQuantidadeMinima(),
            dto.getDataValidade(),
            dto.getCategoria(),
            dto.getFornecedor()
        );

        return repository.save(insumo);
    }

    @Override
    public List<Insumo> findAll() { return repository.findAll(); }

    @Override
    public Insumo findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Insumo não encontrado com id: " + id));
    }

    @Override
    public Insumo update(Long id, @Valid InsumoUpdateDTO dto) {
        Insumo insumo = findById(id);
        if (dto.getQuantidade() < 0) throw new IllegalArgumentException("Quantidade não pode ser negativa");
        if (dto.getQuantidadeMinima() < 0) throw new IllegalArgumentException("Quantidade mínima não pode ser negativa");

        insumo.setNome(dto.getNome());
        insumo.setQuantidade(dto.getQuantidade());
        insumo.setQuantidadeMinima(dto.getQuantidadeMinima());
        insumo.setDataValidade(dto.getDataValidade());
        insumo.setCategoria(dto.getCategoria());
        insumo.setFornecedor(dto.getFornecedor());
        return repository.save(insumo);
    }

    @Override
    public void delete(Long id) {
        Insumo insumo = findById(id);
        repository.delete(insumo);
    }

    @Override
    public List<Insumo> findBelowMinimum() {
        return repository.findAll().stream()
                .filter(i -> i.getQuantidade() != null && i.getQuantidadeMinima() != null && i.getQuantidade() < i.getQuantidadeMinima())
                .toList();
    }

    @Override
    public List<Insumo> findExpiringWithinDays(int days) {
        LocalDate to = LocalDate.now().plusDays(days);
        return repository.findByDataValidadeLessThanEqual(to);
    }

    @Override
    public List<Insumo> findByCategory(String categoria) { return repository.findByCategoria(categoria); }

    @Override
    public List<Insumo> findBySupplier(String fornecedor) { return repository.findByFornecedor(fornecedor); }

    public List<Insumo> getAll() {
        return repository.findAll();
    }

    public Insumo getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo não encontrado"));
    }
}
