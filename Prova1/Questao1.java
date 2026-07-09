import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual a idade do aluno?");
        int idade = sc.nextInt();
        System.out.println("Qual a frequência cardíaca do aluno?");
        int frequencia = sc.nextInt();

        if (idade >= 60 && frequencia >= 140){
            System.out.println("Alerta máximo");
        } else if (frequencia >= 140 && frequencia < 180){
            System.out.println("Esforço alto");
        } else if (frequencia >= 180){
            System.out.println("Esforço crítico");
        } else {
            System.out.println("Esforço normal");
        }

        sc.close();
    }

}
