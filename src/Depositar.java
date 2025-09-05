import java.util.Scanner;

public class Depositar {

    public void deposito(Banco saldo, double monto){
        System.out.println("Ingresa el valor a depositar");
        Scanner sc = new Scanner(System.in);
        monto = sc.nextDouble();
        saldo+=monto;
        System.out.println("Monto depositado "+saldo);
    }
}
