package paquete_par;

import java.util.Scanner;
import java.util.logging.Logger;  

public class NumeroPar {

    // Instancia del logger
    private static final Logger logger = Logger.getLogger(NumeroPar.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ogger en lugar de System.out.print
        logger.info("Ingresa un número: ");
        
        int numero = scanner.nextInt();

        // Llamada al método
        numeroPar(numero);

        scanner.close();
    }

    // metodo renombrado
    static void numeroPar(int numero) {
        if (numero % 2 == 0) {
            logger.info("El numero es par");
        } else {
            logger.info("El numero es impar");
        }
    }
}
