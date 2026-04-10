import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numeroAleatorio = (new Random()).nextInt(100);
        int chances = 0;
        int chute = 0;

        while(chances < 5) {
            System.out.print("Qual número você acha que é? ");
            chute = leitor.nextInt();
            ++chances;
            if (chute == numeroAleatorio) {
                System.out.println("Parabéns, você acertou o número em " + chances + " tentativas!");
                break;
            }

            if (chute > numeroAleatorio) {
                System.out.println("O número digitado é menor que " + chute);
            } else {
                System.out.println("O número digitado é maior que " + chute);
            }
        }

        if (chances == 5 && chute != numeroAleatorio) {
            System.out.println("Você perdeu. O número era: " + numeroAleatorio);
        }

    }
}
