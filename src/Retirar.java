import java.util.Scanner;

public class Retirar {
    private double monto;
    private double saldo=0;

    public void retiro(){
        System.out.println("Ingresa el monto a reitar");
        Scanner sc = new Scanner(System.in);
        monto = sc.nextDouble();
        saldo=-monto;
        System.out.println("Monto retirado "+saldo);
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
}
