import java.util.Scanner;

public class alunoMedia{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double []notas = new Double[8];

        //Receber as notas
        System.out.println("Digite as notas do aluno:");
        for (int i = 0; i < notas.length; i++){
        System.out.println("nota" + (i+1)+":");
        notas[i] = scanner.nextDouble();}

        //Calcular a média Bimestral
        double bimestral1 = (notas [0]+notas[1])/2;
        double bimestral2 = (notas [2]+notas[3])/2;
        double bimestral3 = (notas [4]+notas[5])/2;
        double bimestral4 = (notas [6]+notas[7])/2;

        //média Semestral
        double semestral1 = (bimestral1 + bimestral2)/2;
        double semestral2 = (bimestral3 + bimestral4)/2;

        //média Final
        double mediaFinal = (semestral1 + semestral2)/2;

        //Exibir os resultados
        System.out.printf("1° Bimestre: %.1f%n",bimestral1);
        System.out.printf("2° Bimestre: %.1f%n",bimestral2);
        System.out.printf("1° Semestre: %.1f%n",semestral1);
        System.out.println("-------------------");
        System.out.printf("3° Bimestre: %.1f%n",bimestral3);
        System.out.printf("4° Bimestre: %.1f%n",bimestral4);
        System.out.printf("2° Semestre: %.1f%n",semestral2);
        System.out.println("--------------------");
        System.out.printf("Média Final: %.1f%n",mediaFinal);
        scanner.close();

    }
}