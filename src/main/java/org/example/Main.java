package org.example;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    static void main() {
        // Cria um estacionamento com capacidade para 50 vagas
        Estacionamento estacionamento = new Estacionamento(50);
        Scanner sc = new Scanner(System.in);

        int resposta; // Variável usada para capturar a escolha do menu

        do {
            // Exibe o menu principal
            System.out.println("𝚂𝚎𝚓𝚊 𝚋𝚎𝚖 𝚟𝚒𝚗𝚍𝚘 𝚊𝚘 𝚊𝚙𝚕𝚒𝚌𝚊𝚝𝚒𝚟𝚘...");
            System.out.println("Selecione dentre as opções: ");
            System.out.println("[1] Registrar entrada ");
            System.out.println("[2] Registrar saída ");
            System.out.println("[3] Mostrar quantidade de vagas disponíveis ");
            System.out.println("[4] Mostrar todos os veículos presentes ");
            System.out.println("[5] Pesquisar veículo por placa ");
            System.out.println("[6] Relatório de faturamento ");
            System.out.println("[7] Saída ");

            resposta = sc.nextInt(); // Lê a opção escolhida

            // -----------------------------
            // OPÇÃO 1 – REGISTRAR ENTRADA
            // -----------------------------
            if (resposta == 1) {
                System.out.println("Informe a placa: ");
                String placa = sc.next();
                System.out.println("Informe o modelo: ");
                String modelo = sc.next();
                System.out.println("Você deseja registrar uma moto ou carro? ");
                String tipo = sc.next();

                if(tipo.equalsIgnoreCase("Moto") || tipo.equalsIgnoreCase("Carro")){

                    // Cria um novo objeto Veículo
                    Veiculo veiculo = new Veiculo(placa, modelo, tipo);

                    // Registra a hora atual como hora de entrada
                    veiculo.setHoraEntrada(LocalTime.now());

                    // Adiciona veículos na lista de vagas ocupadas
                    estacionamento.getVagas().add(veiculo);

                    System.out.println("Veículo registrado com sucesso! ");

                }

                else{
                    System.out.println("Digite um veículo válido...");
                }
            }
            // -----------------------------
            // OPÇÃO 2 – REGISTRAR SAÍDA
            // -----------------------------
            else if (resposta == 2) {
                System.out.println("Digite a placa desejada: ");
                String coletaPlaca = sc.next();

                // Busca veículos pela placa
                Veiculo veiculo = estacionamento.buscaPlaca(coletaPlaca);

                if (veiculo == null) {
                    System.out.println("Veículo não encontrado...");
                } else {
                    // Registra hora de saída
                    veiculo.sethoraSaida(LocalTime.parse("18:00")); // Adicionar parse para forçar a hora e testar.

                    // Calcula o tempo total no estacionamento
                    Duration tempoTotal = Duration.between(veiculo.getHoraEntrada(), veiculo.gethoraSaida());
                    int minutos = (int) tempoTotal.toMinutes();

                    // Caso veículos saia no mesmo minuto, não cobra
                    if (minutos == 0) {
                        System.out.println("Preço total: R$0,00");
                    } else {
                        // Calcula horas e arredonda se necessário (se sobrar minuto, irá contar 1 hora de qualquer jeito)
                        int restante = minutos % 60;
                        int horasTotais = minutos / 60;

                        if (restante != 0) {
                            horasTotais++; // Arredonda para cima
                        }

                        int precoTotal;
                        if(veiculo.getTipo().equalsIgnoreCase("Carro")){
                            // Cálculo do preço: 4 reais + 8 reais por hora
                            precoTotal = (horasTotais * 8) + 4;
                        }
                        else{
                            precoTotal = (horasTotais * 5) + 3;
                        }
                        System.out.println("O preço total foi de: R$" + precoTotal);

                        // Soma ao faturamento total do estacionamento
                        estacionamento.setFaturamento(estacionamento.getFaturamento() + precoTotal);
                    }

                    // Remove veículos da lista após saída
                    estacionamento.getVagas().remove(veiculo);
                }
            }

            // -----------------------------------------------
            // OPÇÃO 3 – MOSTRAR QUANTIDADE DE VAGAS LIVRES
            // -----------------------------------------------
            else if (resposta == 3) {
                int vagasDisponiveis = estacionamento.getLotacaoMaxima() - estacionamento.getVagas().size();
                System.out.println("A quantidade de vagas disponíveis é: " + vagasDisponiveis);
            }

            // -----------------------------------------------
            // OPÇÃO 4 – LISTAR TODOS OS VEÍCULOS PRESENTES
            // -----------------------------------------------
            else if (resposta == 4) {
                System.out.println("Essa é a lista do veículos estacionados: ");
                for (int i = 0; i < estacionamento.getVagas().size(); i++) {
                    System.out.println(estacionamento.getVagas().get(i).getPlaca());
                }
            }

            // -----------------------------------------------
            // OPÇÃO 5 – PESQUISAR VEÍCULO POR PLACA
            // -----------------------------------------------
            else if (resposta == 5) {
                System.out.println("Digite a placa desejada: ");
                String coletaPlaca = sc.next();

                Veiculo veiculo = estacionamento.buscaPlaca(coletaPlaca);

                if (veiculo == null) {
                    System.out.println("Essa placa não existe...");
                } else {
                    // Exibe horário de entrada formatado
                    DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");
                    System.out.println("Veículo encontrado... Horário de entrada: ");
                    System.out.println(veiculo.getHoraEntrada().format(formatador));
                }
            }

            // -----------------------------------------------
            // OPÇÃO 6 – MOSTRAR FATURAMENTO TOTAL
            // -----------------------------------------------
            else if (resposta == 6) {
                System.out.println("O total arrecadado foi de: R$" + estacionamento.getFaturamento());
            }

            // -----------------------------------------------
            // OPÇÃO INVÁLIDA
            // -----------------------------------------------
            else if(resposta != 7){
                System.out.println("[ERROR] Opção Inválida");
            }

        } while (resposta != 7); // Encerra quando o usuário digita 7

        sc.close();
    }
}
