import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        public class Main {
            public static void main(String[] args) {
                int numero = new Random().nextInt(100);
                Scanner input = new Scanner(System.in);
                while (true){
                    System.out.println("Adivine un número: ");
                    int str = input.nextInt();
                    if (str == numero){
                        System.out.println("Has acertado!!!!!");
                        break;
                    } else if (str < numero) {
                        System.out.println("El número es mayor");
                    }
                    else {
                        System.out.println("El número es menor");
                    }
                }
            }
        }
    }
}