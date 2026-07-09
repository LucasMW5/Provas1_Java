import java.util.Scanner;

public class Questao3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual o tipo de combustível");
        System.out.println("G- Gasolina -> R$5,80");
        System.out.println("E- Etanol -> R$4,30");
        System.out.println("D- Diesel -> R$6,20");
        char combustivel = sc.next().toUpperCase().charAt(0);
        System.out.println("Digite a quantidade de litros:");
        double litros = sc.nextDouble();

        double valorTotal = litros*combustivel;
        

        if (combustivel == 'G'){
            valorTotal = litros * 5.80;
        } else if (combustivel == 'E'){
            valorTotal = litros * 4.30;
        } else if (combustivel == 'D'){
            valorTotal = litros * 6.20;
        }
        if (litros >= 30){
            valorTotal *= 0.93;
        }
        System.out.printf("Valor final a pagar: R$%.2f",valorTotal);

        sc.close();
    }

}
