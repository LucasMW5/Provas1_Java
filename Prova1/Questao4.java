import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a nota");
        double nota1 = sc.nextDouble();
        System.out.println("Digite a nota 2");
        double nota2 = sc.nextDouble();

        double media = (nota1 + nota2)/2;

        if (nota1 >= 9 && media <= 9.5 || nota2 >=9 && media <= 9.5){
            media += 0.5;
        }
        if (media > 10){
            media = 10; 
        }
        if (media >= 7){
            System.out.println("Média: "+media+". Aprovado");
        } else if (media >= 5){
            System.out.println("Média: "+media+". Recuperação");
        } else{
            System.out.println("Média: "+media+". Reprovado");
        }
        

        sc.close();
    }

}
