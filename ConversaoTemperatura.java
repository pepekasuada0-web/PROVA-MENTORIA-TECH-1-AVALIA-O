import java.util.Scanner;

public class ConversaoTemperatura {
    public static void main(String[] args) {
        // Criando scanner para entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicitando a temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Convertendo para Fahrenheit
        double fahrenheit = (celsius * 9 / 5) + 32;

        // Convertendo para Kelvin
        double kelvin = celsius + 273.15;

        // Exibindo os resultados de forma clara
        System.out.println();
        System.out.printf("Temperatura em Celsius: %.1f °C%n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.1f °F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K%n", kelvin);

        // Fechando o scanner
        scanner.close();
    }
}
