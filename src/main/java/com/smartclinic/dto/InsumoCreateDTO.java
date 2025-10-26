package com.smartclinic.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class InsumoCreateDTO {
    @NotBlank
    private String nome;

    @NotNull
    @Min(0)
    private Integer quantidade;

    @NotNull
    @Min(0)
    private Integer quantidadeMinima;

    private LocalDate dataValidade;
    private String categoria;
    private String fornecedor;

    public InsumoCreateDTO(String nome, Integer quantidade, Integer quantidadeMinima, LocalDate dataValidade, String categoria, String fornecedor) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.quantidadeMinima = quantidadeMinima;
        this.dataValidade = dataValidade;
        this.categoria = categoria;
        this.fornecedor = fornecedor;
    }

    public InsumoCreateDTO() {

    }

    // Getters e setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    public Integer getQuantidadeMinima() { return quantidadeMinima; }
    public void setQuantidadeMinima(Integer quantidadeMinima) { this.quantidadeMinima = quantidadeMinima; }
    public LocalDate getDataValidade() { return dataValidade; }
    public void setDataValidade(LocalDate dataValidade) { this.dataValidade = dataValidade; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getFornecedor() { return fornecedor; }
    public void setFornecedor(String fornecedor) { this.fornecedor = fornecedor; }
}
