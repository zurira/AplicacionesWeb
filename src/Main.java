import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Depositar depo = new Depositar();
        Retirar reti = new Retirar();
        Consultar consul = new Consultar();
        Banco saldo = new Banco();

        int opcion;

        do {
            System.out.println("\nBanco\n1.Depositar\n2.Retirar\n3.Consultar\n4.Salir");
            System.out.println("Ingresa una opción ");
            Scanner scan = new Scanner(System.in);
            opcion = scan.nextInt();

            switch(opcion){
                case 1:
                    System.out.println("Ingresa el monto a depositar");
                    double monto =scan.nextDouble();
                    depo.deposito(saldo, monto);
                    break;

                case 2:
                    System.out.println("Ingresa el monto a retirar");
                    double montoRetiro = scan.nextDouble();
                    reti.retiro(saldo, montoRetiro);
                    break;

                case 3:
                    consul.consulta(saldo);
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida");

            }

        }while(opcion!=4);

    }
}