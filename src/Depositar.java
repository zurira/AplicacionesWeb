import java.util.Scanner;

public class Depositar {

    public void deposito(Banco saldo, double monto){
      if(monto>0){
          saldo.setSaldo(saldo.getMonto()+monto);
          System.out.println("Depósito de" +monto+ "realizado exitosamente");
      } else {
          System.out.println("Ingrese un monto válido");
      }
    }
}
