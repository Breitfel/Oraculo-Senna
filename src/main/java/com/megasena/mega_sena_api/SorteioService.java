package com.megasena.mega_sena_api;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SorteioService {
    private final List<MegaSenaSorteio> historico;

    // Inicializa o histórico com os dados da Mega da Virada (Dados Fictícios/Exemplo)
    public SorteioService() {
        historico = Arrays.asList(
                new MegaSenaSorteio(2009, new int[]{10, 27, 40, 46, 49, 58}),
                new MegaSenaSorteio(2010, new int[]{02, 10, 34, 37, 43, 50}),
                new MegaSenaSorteio(2011, new int[]{03, 04, 29, 36, 45, 55}),
                new MegaSenaSorteio(2012, new int[]{14, 32, 33, 36, 41, 52}),
                new MegaSenaSorteio(2013, new int[]{20, 30, 36, 38, 47, 53}),
                new MegaSenaSorteio(2014, new int[]{01, 05, 11, 16, 20, 56}),
                new MegaSenaSorteio(2015, new int[]{02, 18, 31, 42, 51, 56}),
                new MegaSenaSorteio(2016, new int[]{05, 11, 22, 24, 51, 53}),
                new MegaSenaSorteio(2017, new int[]{03, 06, 10, 17, 34, 37}),
                new MegaSenaSorteio(2018, new int[]{05, 10, 12, 18, 25, 33}),
                new MegaSenaSorteio(2019, new int[]{03, 35, 38, 40, 57, 58}),
                new MegaSenaSorteio(2020, new int[]{17, 20, 22, 35, 41, 42}),
                new MegaSenaSorteio(2021, new int[]{12, 15, 23, 32, 33, 46}),
                new MegaSenaSorteio(2022, new int[]{04, 05, 10, 34, 58, 59}),
                new MegaSenaSorteio(2023, new int[]{21, 24, 33, 41, 48, 56}),
                new MegaSenaSorteio(2024, new int[]{01, 17, 19, 29, 50, 57})
                // **IMPORTANTE:** Use os dados reais e completos!
        );
    }


    private Map<Integer, Integer> calcularFrequencia() {
        Map<Integer, Integer> frequencia = new HashMap<>();
        // Inicializa o mapa com 0 ocorrências para todos os 60 números.
        for (int i = 1; i <= 60; i++) {
            frequencia.put(i, 0);
        }

        // Percorre o histórico e incrementa a contagem.
        for (MegaSenaSorteio sorteio : historico) {
            for (int numero : sorteio.getNumerosSorteados()) {
                frequencia.put(numero, frequencia.get(numero) + 1);
            }
        }
        return frequencia;
    }


    public List<Integer> getNumerosMaisFrequentes(int topN) {
        Map<Integer, Integer> frequencia = calcularFrequencia();

        return frequencia.entrySet().stream()
                // Ordena as entradas pela frequência em ordem decrescente
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(topN)
                .map(Map.Entry::getKey) // Pega apenas o número (chave)
                .collect(Collectors.toList());
    }


    public List<Integer> getNumerosNaoSorteados() {
        Map<Integer, Integer> frequencia = calcularFrequencia();

        return frequencia.entrySet().stream()
                .filter(entry -> entry.getValue() == 0) // Filtra os que a contagem é zero
                .map(Map.Entry::getKey) // Pega apenas o número
                .collect(Collectors.toList());
    }


    public List<Integer> gerarSugestao() {
        Map<Integer, Integer> frequencia = calcularFrequencia();
        List<Integer> sugestao = new ArrayList<>();

        // Ordena todos os 60 números pela sua frequência, do MENOS frequente ao MAIS frequente
        List<Integer> numerosPorFrequencia = frequencia.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());


        // 1. Pega os 3 números MENOS frequentes (baseado na teoria do "atraso")
        sugestao.addAll(numerosPorFrequencia.subList(0, 3));

        // 2. Pega os 3 números MAIS frequentes (baseado na teoria da "tendência")
        int totalNumeros = numerosPorFrequencia.size();
        sugestao.addAll(numerosPorFrequencia.subList(totalNumeros - 3, totalNumeros));

        // Garante que a sugestão tenha exatamente 6 números, ordenados
        return sugestao.stream()
                .distinct() // Remove duplicatas (se a estratégia as gerar, o que é improvável aqui)
                .sorted()
                .limit(6) // Garante que serão apenas 6 números
                .collect(Collectors.toList());
    }

}
