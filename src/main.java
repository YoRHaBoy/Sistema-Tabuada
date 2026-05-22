import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int tabuada = 1;
        int resultado = 0;
        int escolha = 0;
        String frase;

        do {
            System.out.println("Sistema Tabuada\nInsira o valor (Inteiro) que deseja saber a tabuada:");

            int valor = scanner.nextInt();

            while (tabuada <= 10) {
                resultado = valor * tabuada;
                System.out.println(resultado);
                tabuada++;
            }

            tabuada = 1;

            System.out.println("Deseja continuar no programa?\n1 - Continuar\n2 - Sair");
            escolha =  scanner.nextInt();

            if (escolha == 1){
                System.out.println("Digite uma frase para continuar");
                frase = scanner.next();
                System.out.println(frase);
            }

        }while (escolha != 2);

        System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
        scanner.close();
    }
}
