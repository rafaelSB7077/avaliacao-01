import java.util.Scanner;

public class temperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Entrada de temperatura
        System.out.print("Digite a temperatura em Celsius");
        double celsius = scanner.nextDouble();

        //Conversão para Fahrenheit
        double fahrenheit = (celsius * 9/5) + 32;
        double Kelvin = celsius + 273.15;

        //Saída
        System.out.println("\n Reseltado");
        System.out.printf("Temperatura em Celsius:%.2f%n°C%n",celsius);
        System.out.printf("temperatura em Fahrenheit : %.2f%n°F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f%n°K%n", Kelvin);
        scanner.close();

    }
}
