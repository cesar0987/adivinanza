import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeroAleatorio = (new Random().nextInt(10)) +1;
        int contador = 3;
        int numeroSeleccionado = 0;
        while (contador != 0){
            System.out.println("Juego de Adivinanzas");
            System.out.println("Ingrese un número entre 1 y 10 (o una letra para salir): \"");

            if (!teclado.hasNextInt()) {
                System.out.println("⚠️ Ingresaste una letra o símbolo. Saliendo del programa...");
                break; // Sale del bucle
            }

            numeroSeleccionado = teclado.nextInt();

            if (numeroSeleccionado < 1 || numeroSeleccionado > 10) {
                System.out.println("❌ Número fuera del rango. Intente nuevamente.");
                continue; // vuelve al inicio del bucle sin descontar intento
            }


            if (numeroSeleccionado == numeroAleatorio) {
                System.out.println("🎉 ¡Felicidades! Adivinaste el número.");
                break;
            } else if (numeroSeleccionado > numeroAleatorio) {
                contador--;
                System.out.println("Tu número es mayor. Te quedan " + contador + " intentos.");
            } else {
                contador--;
                System.out.println("Tu número es menor. Te quedan " + contador + " intentos.");
            }

            if(contador==0){
                System.out.println("Lo siento, no conseguiste adivinar el número en 3 intentos. El número era " + numeroAleatorio);
            }

            }
            teclado.nextLine();
        }

        teclado.close();
    }
}