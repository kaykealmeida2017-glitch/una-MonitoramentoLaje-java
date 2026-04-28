package MonitoramentoLaje;
import java.util.Scanner;

public class MonitoramentoLaje {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double cargaProjeto = 15.0;
        double limiteSeguranca = 0.8;

            System.out.println("---- SISTEMA SAFEBUILD: MONITORAMENTO DE CARGA ----");
            System.out.print("Digite a leitura atual do sensor (kN/m²): ");
        double cargaAtual = scanner.nextDouble();

            if (cargaAtual < limiteSeguranca) {
                System.out.println("Status: VERDE - Carga dentro do limite de segurança.");
            } else if (cargaAtual >= limiteSeguranca && cargaAtual < cargaProjeto) {
                System.out.println("Status: AMARELO(ALERTA)");
                System.out.println("Decisao: Reduzir velocidade de concretagem e evacuar pessoal nao essencial.");
            } else {
                System.out.println("Status: VERMELHO(CRITICO)");
                System.out.println("Decisao: INTERROMPER IMEDIATAMENTE: Risco de colapso das escoras");
            }
            if (cargaAtual > cargaProjeto) {
                System.out.println("ALERTA ADICIONAL: Possivel falha catastrofica iminente. Evacuar area total");
            }
            scanner.close();
    }
}