import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escolha o plano");
        System.out.printf("Planos disponíveis: %n Plano 1 -> R$100"
                            +"%n Plano 2 -> R$200 %n Plano 3 -> R$400%n");
        int plano = sc.nextInt();
        System.out.println("É aluno antigo?");
        char antigo = sc.next().toUpperCase().charAt(0);

        double desconto;

        if (antigo == 'S' && plano == 3){
            desconto = 0.85;
        } else if (antigo == 'S'){
            desconto = 0.85;
        } else if (plano == 3){
            desconto = 0.9;
        } else{
            desconto = 1;
        } 
        double valor = plano * desconto;
        switch (plano) {
            case 1:
                valor = 100 * desconto;
                System.out.println("Valor final: R$"+ valor);
                break;

            case 2:
                valor = 200 * desconto;
                System.out.println("Valor final: R$"+ valor);
                break;

            case 3:
                valor = 400 * desconto;
                System.out.println("Valor final: R$"+ valor);
                break;

            default:
                System.out.println("Plano não existe");
                break;
        }
        
        sc.close();
    }

}
