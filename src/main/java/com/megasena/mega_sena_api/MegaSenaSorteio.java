package com.megasena.mega_sena_api;

import java.util.Arrays;

public class MegaSenaSorteio {
    private int ano;

    private int[] numerosSorteados;


    public MegaSenaSorteio(int ano, int[] numerosSorteados) {
        this.ano = ano;
        this.numerosSorteados = numerosSorteados;
    }


    public MegaSenaSorteio() {
    }



    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int[] getNumerosSorteados() {
        return numerosSorteados;
    }

    public void setNumerosSorteados(int[] numerosSorteados) {
        this.numerosSorteados = numerosSorteados;
    }

    // Método ToString para facilitar a visualização no log (opcional, mas útil)
    @Override
    public String toString() {
        return "MegaSenaSorteio{" +
                "ano=" + ano +
                ", numerosSorteados=" + Arrays.toString(numerosSorteados) +
                '}';
    }
}
