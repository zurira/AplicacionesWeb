import java.util.Scanner;

public class Depositar {
    private double monto;
    private double saldo=0;

    public Depositar(){

    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void deposito(){
        System.out.println("Ingresa el valor a depositar");
        Scanner sc = new Scanner(System.in);
        monto = sc.nextDouble();
        saldo+=monto;
        System.out.println("Monto depositado "+saldo);
    }
}
