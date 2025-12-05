package com.cortagasto.service;

import com.cortagasto.dto.GastoRequest;
import com.cortagasto.exception.ResourceNotFoundException;
import com.cortagasto.model.Gasto;
import com.cortagasto.repository.GastoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Camada de serviço que contém a lógica de negócio para gerenciamento de gastos.
 */
@Service
public class GastoService {
    
    private final GastoRepository gastoRepository;
    
    @Autowired
    public GastoService(GastoRepository gastoRepository) {
        this.gastoRepository = gastoRepository;
    }
    
    /**
     * Cria um novo gasto.
     */
    public Gasto criarGasto(GastoRequest request) {
        Gasto gasto = new Gasto();
        gasto.setDescricao(request.getDescricao());
        gasto.setValor(request.getValor());
        gasto.setData(request.getData());
        gasto.setCategoria(request.getCategoria() != null ? request.getCategoria() : "Outros");
        
        return gastoRepository.save(gasto);
    }
    
    /**
     * Lista todos os gastos.
     */
    public List<Gasto> listarTodos() {
        return gastoRepository.findAll();
    }
    
    /**
     * Busca um gasto por ID.
     * @throws ResourceNotFoundException se o gasto não for encontrado
     */
    public Gasto buscarPorId(Long id) {
        return gastoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gasto com ID " + id + " não encontrado"));
    }
    
    /**
     * Atualiza um gasto existente.
     * @throws ResourceNotFoundException se o gasto não for encontrado
     */
    public Gasto atualizarGasto(Long id, GastoRequest request) {
        Gasto gasto = buscarPorId(id);
        
        gasto.setDescricao(request.getDescricao());
        gasto.setValor(request.getValor());
        gasto.setData(request.getData());
        gasto.setCategoria(request.getCategoria() != null ? request.getCategoria() : "Outros");
        
        return gastoRepository.save(gasto);
    }
    
    /**
     * Remove um gasto.
     * @throws ResourceNotFoundException se o gasto não for encontrado
     */
    public void removerGasto(Long id) {
        Gasto gasto = buscarPorId(id);
        gastoRepository.deleteById(gasto.getId());
    }
    
    /**
     * Filtra gastos por categoria.
     */
    public List<Gasto> filtrarPorCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("A categoria não pode ser vazia");
        }
        return gastoRepository.findByCategoria(categoria);
    }
    
    /**
     * Filtra gastos por mês.
     */
    public List<Gasto> filtrarPorMes(int ano, int mes) {
        if (ano < 1900 || ano > 2100) {
            throw new IllegalArgumentException("Ano inválido. Deve estar entre 1900 e 2100");
        }
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mês inválido. Deve estar entre 1 e 12");
        }
        return gastoRepository.findByMes(ano, mes);
    }
    
    /**
     * Calcula o total gasto no mês atual.
     */
    public BigDecimal calcularTotalMesAtual() {
        return gastoRepository.calcularTotalMesAtual();
    }
}

