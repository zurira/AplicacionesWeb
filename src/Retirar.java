import java.util.Scanner;

public class Retirar {

    public void retiro(Banco saldo, double monto){
        if(monto>0){
            saldo.setSaldo(saldo.getSaldo()-monto);
            System.out.println("Retiro de" +monto + "realizado exitosamente");
        }else {
            System.out.println("Ingrese un monto válido");
        }
    }
}
