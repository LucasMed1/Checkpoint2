package com.cortagasto.dto;

import com.cortagasto.model.Gasto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO de resposta para representar um gasto na API.
 */
public class GastoResponse {
    
    private Long id;
    private String descricao;
    private BigDecimal valor;
    private LocalDate data;
    private String categoria;
    
    public GastoResponse() {
    }
    
    public GastoResponse(Long id, String descricao, BigDecimal valor, LocalDate data, String categoria) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }
    
    public static GastoResponse fromEntity(Gasto gasto) {
        return new GastoResponse(
            gasto.getId(),
            gasto.getDescricao(),
            gasto.getValor(),
            gasto.getData(),
            gasto.getCategoria()
        );
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public BigDecimal getValor() {
        return valor;
    }
    
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
    
    public LocalDate getData() {
        return data;
    }
    
    public void setData(LocalDate data) {
        this.data = data;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}



