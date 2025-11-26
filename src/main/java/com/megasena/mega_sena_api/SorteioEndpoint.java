package com.megasena.mega_sena_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // 1. Define que a classe é um controlador REST
@RequestMapping("/api/mega-da-virada") // 2. Define o caminho base (URL) para todos os métodos

public class SorteioEndpoint {
    private final SorteioService sorteioService;

    // 3. Injeção de Dependência: O Spring automaticamente cria e fornece a SorteioService
    @Autowired
    public SorteioEndpoint(SorteioService sorteioService) {
        this.sorteioService = sorteioService;
    }

    /**
     * Endpoint: GET /api/mega-da-virada/sugestao
     * Retorna: Uma sugestão de 6 números.
     */
    @GetMapping("/sugestao")
    public List<Integer> getSugestao() {
        return sorteioService.gerarSugestao();
    }

    /**
     * Endpoint: GET /api/mega-da-virada/mais-frequentes?topN=5
     * Retorna: Os números que mais caíram (Top N).
     */
    @GetMapping("/mais-frequentes")
    public List<Integer> getMaisFrequentes(@RequestParam(defaultValue = "10") int topN) {
        // O valor padrão será 10 se o parâmetro 'topN' não for fornecido na URL
        return sorteioService.getNumerosMaisFrequentes(topN);
    }

    /**
     * Endpoint: GET /api/mega-da-virada/nunca-sorteados
     * Retorna: Os números que nunca foram sorteados.
     */
    @GetMapping("/nunca-sorteados")
    public List<Integer> getNuncaSorteados() {
        return sorteioService.getNumerosNaoSorteados();
    }
}
