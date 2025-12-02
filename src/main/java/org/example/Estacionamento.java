package org.example;

import java.util.ArrayList;

public class Estacionamento {

    // Lista que representa todas as vagas ocupadas (cada elemento é um Carro)
    private ArrayList<Veiculo> vagas;

    // Quantidade máxima de veículos que o estacionamento suporta
    private int lotacaoMaxima;

    // Valor total arrecadado com as saídas dos veículos
    private double faturamento;

    // Construtor: recebe a lotação máxima e inicia faturamento em 0
    // Também inicializa o ArrayList já com capacidade igual à lotação
    public Estacionamento(int lotacaoMaxima) {
        this.lotacaoMaxima = lotacaoMaxima;
        this.faturamento = 0;
        this.vagas = new ArrayList<>(lotacaoMaxima);
    }

    // Setter para alterar a lotação máxima
    public void setLotacaoMaxima(int lotacaoMaxima) {
        this.lotacaoMaxima = lotacaoMaxima;
    }

    // Getter da lotação máxima
    public int getLotacaoMaxima() {
        return this.lotacaoMaxima;
    }

    // Getter do faturamento total
    public double getFaturamento() {
        return this.faturamento;
    }

    // Retorna a lista de vagas ocupadas
    public ArrayList<Veiculo> getVagas() {
        return this.vagas;
    }

    // Setter para atualizar o faturamento
    public void setFaturamento(double faturamento) {
        this.faturamento = faturamento;
    }

    // Metodo para procurar um carro pela placa
    // Retorna o objeto Carro se a placa existir, senão retorna null
    public Veiculo buscaPlaca(String placa) {
        for (int i = 0; i < vagas.size(); i++) {
            if (placa.equals(vagas.get(i).getPlaca()))
                return vagas.get(i);
        }
        return null;
    }
}