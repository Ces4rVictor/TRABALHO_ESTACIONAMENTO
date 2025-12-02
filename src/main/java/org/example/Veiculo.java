package org.example;

import java.time.LocalTime;

public class Veiculo {

    // Atributos básicos do carro
    // placa → identifica o veículo
    // modelo → nome/modelo do carro
    // horaEntrada e horaSaida → registram horários no estacionamento
    private String placa;
    private String modelo;
    private LocalTime horaEntrada;
    private LocalTime horaSaida;
    private String tipo;

    // Construtor: cria um carro com placa e modelo
    // Obs: horaEntrada e horaSaida serão definidas depois
    public Veiculo(String placa, String modelo, String tipo){
        this.placa = placa;
        this.modelo = modelo;
        this.tipo = tipo;
    }

    // Métodos getters e setters
    // (Get = pega o valor | Set = altera o valor)

    public void setPlaca(String placa){
        this.placa = placa;
    }

    public String getPlaca(){
        return placa;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public String getModelo(){
        return modelo;
    }

    // Registra o horário de entrada no estacionamento
    public void setHoraEntrada(LocalTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public LocalTime getHoraEntrada(){
        return horaEntrada;
    }

    // Registra o horário de saída do estacionamento
    public LocalTime gethoraSaida(){
        return horaSaida;
    }

    public void sethoraSaida(LocalTime horaSaida){
        this.horaSaida = horaSaida;

    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

}
