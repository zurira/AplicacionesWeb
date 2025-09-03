import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Banco\n1.Depositar\n2.Retirar\n3.Consultar");
        System.out.println("Ingresa una opción");
        Scanner op = new Scanner(System.in);
        int opcion = op.nextInt();
        switch(opcion){
            case 1:
                Depositar depo = new Depositar();
                depo.deposito();
                break;
            case 2:
        }
    }
}