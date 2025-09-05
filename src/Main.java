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
                    System.out.println("Ingresa el monto a deposirar");
                    double monto =scan.nextDouble();
                    depo.deposito(saldo, monto);
                    break;
            }

        }while(opcion!=4);

    }
}