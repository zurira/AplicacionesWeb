import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Depositar depo = new Depositar();
        Retirar reti = new Retirar();
        Consultar consul = new Consultar();

        int opcion;

        do {
            System.out.println("\nBanco\n1.Depositar\n2.Retirar\n3.Consultar\n4.Salir");
            System.out.println("Ingresa una opción ");
            Scanner op = new Scanner(System.in);
            opcion = op.nextInt();

        }while(opcion!=4);

    }
}