class CuentaBancaria {

    private int saldo = 1000;

    public synchronized void retirar(String cliente, int monto) {

        if (saldo >= monto) {

            System.out.println(cliente + " está retirando " + monto);

            saldo -= monto;

            System.out.println("Saldo restante: " + saldo);
        } else {
            System.out.println(cliente + " no puede retirar. Saldo insuficiente.");
        }
    }
}

class Cliente extends Thread {

    private CuentaBancaria cuenta;
    private String nombre;

    public Cliente(CuentaBancaria cuenta, String nombre) {
        this.cuenta = cuenta;
        this.nombre = nombre;
    }

    public void run() {
        cuenta.retirar(nombre, 400);
    }
}

public class Banco {

    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaBancaria();

        Cliente c1 = new Cliente(cuenta, "Cliente 1");
        Cliente c2 = new Cliente(cuenta, "Cliente 2");
        Cliente c3 = new Cliente(cuenta, "Cliente 3");

        c1.start();
        c2.start();
        c3.start();
    }
}
