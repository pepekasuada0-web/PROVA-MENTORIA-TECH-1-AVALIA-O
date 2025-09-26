import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8]; // Armazena as 8 notas
        double primeiroSemestre = 0, segundoSemestre = 0;

        // Leitura das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º Bimestre: ");
            notas[i] = scanner.nextDouble();
        }

        // Exibindo notas e calculando médias semestrais
        System.out.println("\nNotas Bimestrais:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("%dº Bimestre: %.1f%n", (i + 1), notas[i]);
            if (i < 4) {
                primeiroSemestre += notas[i];
            } else {
                segundoSemestre += notas[i];
            }
        }

        // Cálculo das médias
        primeiroSemestre /= 4;
        segundoSemestre /= 4;
        double mediaFinal = (primeiroSemestre + segundoSemestre) / 2;

        // Exibição dos resultados
        System.out.printf("%n1º Semestre: %.1f%n", primeiroSemestre);
        System.out.printf("2º Semestre: %.1f%n", segundoSemestre);
        System.out.printf("Média Final: %.1f%n", mediaFinal);

        scanner.close();
    }
}
