import java.util.Scanner;

public class sinal {
    public static void main(String[] args) {

        Scanner lerTeclado = new Scanner(System.in);

        System.out.print("Velocidade permitida (km/h): ");
        double velocidadePermitida = lerTeclado.nextDouble();

        System.out.print("Velocidade do veículo (km/h): ");
        double velocidadeVeiculo = lerTeclado.nextDouble();

        lerTeclado.close();

        double limiteInfracaoGrave = velocidadePermitida * 1.2;

        String resultado;

        if (velocidadeVeiculo <= velocidadePermitida) {
            resultado = "Sem infração";
        } else if (velocidadeVeiculo <= limiteInfracaoGrave) {
            resultado = "Infração média";
        } else {
            resultado = "Infração grave";
        }

        System.out.println("\n--- Resultado ---");
        System.out.printf("Velocidade permitida: %.1f km/h\n", velocidadePermitida);
        System.out.printf("Velocidade do veículo: %.1f km/h\n", velocidadeVeiculo);
        System.out.println("Situação: " + resultado);
    }
}