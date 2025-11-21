import java.util.Scanner;
public class avaliação2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Informa a temperatura em Graus celsius (ºC): ");
        int celsius = input.nextInt();

        input.close();

        double fahrenheit = (celsius * 9/5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println("|----------------------------------------------|");
        System.err.println("A temperatura em Celsius é de: " + celsius + " ºC");
        System.err.println("A temperatura em Fahrenheit é de: " + fahrenheit + " ºF");
        System.err.println("A temperatura em Kelvin é de: " + kelvin + " K");
        System.out.println("|----------------------------------------------|");

    }
}