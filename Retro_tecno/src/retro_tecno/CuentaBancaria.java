
public class CuentaBancaria {
    private double saldo; 
    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }


    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
        }
    }

    
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes o cantidad no válida.");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public static void main(String[] args) {
        CuentaBancaria miCuenta = new CuentaBancaria(1000.0);
        System.out.println("Saldo inicial: $" + miCuenta.getSaldo());

        miCuenta.depositar(500.0);
        miCuenta.retirar(200.0);
        miCuenta.retirar(1500.0); 
    }
}
