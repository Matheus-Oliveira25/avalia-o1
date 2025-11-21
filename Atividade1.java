import java.util.Scanner;

public class Atividade1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        

        System.out.print("Informe a Primeira nota Mensal: ");
        Double nota1 = input.nextDouble();
        
        System.out.print("Informe a Segunda nota Mensal: ");
        Double nota2 = input.nextDouble();
        
        System.out.print("Informe a Terceira nota Mensal: ");
        Double nota3 = input.nextDouble();

        System.out.print("Informe a Quarta nota Mensal: ");
        Double nota4 = input.nextDouble();

        System.out.print("Informe a Quinta nota Mensal: ");
        Double nota5 = input.nextDouble();

        System.out.print("Informe a Sexta nota Mensal: ");
        Double nota6 = input.nextDouble();

        System.out.print("Informe a Setima nota Mensal: ");
        Double nota7 = input.nextDouble();

        System.out.print("Informe a Oitava nota Mensal: ");
        Double nota8 = input.nextDouble();

        input.close();

        Double bimestre1 = (nota1 + nota2) /2;
        Double bimestre2 = (nota3 + nota4) /2;
        Double bimestre3 = (nota5 + nota6) /2;
        Double bimestre4 = (nota7 + nota8) /2;

        Double semestre1 = (bimestre1 + bimestre2) /2;
        Double semestre2 = (bimestre3 + bimestre4) /2;

        Double mediaFinal = (semestre1 + semestre2) /2;

        System.out.println("|--------------------|");
        System.out.println("1º Bimestre: " + bimestre1);
        System.out.println("2º Bimestre: " + bimestre2);
        System.out.println("1º Semestre: " + semestre1);
        System.out.println("|--------------------|");
        System.out.println("3º Bimestre: " + bimestre3);
        System.out.println("4º Bimestre: " + bimestre4);
        System.out.println("2º Semestre: " + semestre2);
        System.out.println("|--------------------|");
        System.out.println("Média Final: " + mediaFinal);
        System.out.println("|--------------------|");

    }
}