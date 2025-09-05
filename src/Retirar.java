import java.util.Scanner;

public class Retirar {

    public void retiro(Banco saldo, double monto){
        System.out.println("Ingresa el monto a reitar");
        Scanner sc = new Scanner(System.in);
        monto = sc.nextDouble();
        saldo=-monto;
        System.out.println("Monto retirado "+saldo);
    }

}
