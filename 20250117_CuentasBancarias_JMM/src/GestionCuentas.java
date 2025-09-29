import java.util.ArrayList;

/**
 *
 */
class Cuenta {
    private String numCuenta;
    private int saldo;
    /**
     * Clase cuenta con los datos bancarios
     * @param numCuenta
     * @param saldo
     */
    public Cuenta(String numCuenta, int saldo) {
        this.numCuenta = numCuenta;
        this.saldo = saldo;
    }
    /**
     * Getter número de cuenta
     * @return
     */
    public String getnumCuenta() {
        return numCuenta;
    }
    /**
     * Getter del saldo
     * @return
     */
    public int getsaldo() {
        return saldo;
    }
    /**
     * Setter del saldo
     * @param nuevoSaldo
     */
    public void setsaldo(int nuevoSaldo) {
        this.saldo = nuevoSaldo;
    }
}//Cuentas

public class GestionCuentas {//Clase principal

    /**
     * Array con todos los valores iniciales de las cuentas
     * @param args
     */
    public static void main(String[] args) {
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        cuentas.add(new Cuenta("Cuenta 001: ",1000));
        cuentas.add(new Cuenta("Cuenta 002: ",500));
        cuentas.add(new Cuenta("Cuenta 003: ",2000));
        System.out.println(cuentas.get(0).getnumCuenta() + ": " + cuentas.get(0).getsaldo() + " €");
        System.out.println(cuentas.get(1).getnumCuenta() + ": " + cuentas.get(1).getsaldo() + " €");
        System.out.println(cuentas.get(2).getnumCuenta() + ": " + cuentas.get(2).getsaldo() + " €");
        System.out.println();
        modificarSaldoPorValor(cuentas.get(0).getsaldo());
        modificarSaldoPorReferencia(cuentas.get(1));
        Cuenta cuenta1 = cuentas.get(0);
        Cuenta cuenta3 = cuentas.get(2);
        int cantidad = 300;
        realizarTransferencia(cuenta1, cuenta3, cantidad);
        mostratCuentas(cuentas);
    }

    /**
     * Metodo modificarSaldoPorValor donde modificamos el saldo de la cuenta 001 solo dentro del metodo
     * @param saldo
     */
    public static void modificarSaldoPorValor(int saldo) {
        System.out.println("Saldo dentro del método (local): " + (saldo + 500));
        System.out.println("Saldo de la cuenta 001 después del método: " + saldo);
        System.out.println();
    }

    /**
     *
     * @param cuenta
     */
    public static void modificarSaldoPorReferencia(Cuenta cuenta) {
        cuenta.setsaldo(cuenta.getsaldo() + 500);
        System.out.println("Saldo dentro del método: " + cuenta.getsaldo());
        System.out.println("Saldo de la cuenta 002 después del método: " + cuenta.getsaldo());
    }

    public static void realizarTransferencia(Cuenta origen, Cuenta destino, int cantidad) {
        if (origen.getsaldo() >= cantidad) {
            int saldoOrigen = origen.getsaldo();
            origen.setsaldo(saldoOrigen - cantidad);

            int saldoDestino = destino.getsaldo();
            destino.setsaldo(saldoDestino + cantidad);

            System.out.println("\nTransferencia realizada \n" + "Cuenta " + origen.getnumCuenta() + ": " + origen.getsaldo() + " €");
            System.out.println("Cuenta " + destino.getnumCuenta() + ": " + destino.getsaldo() + " €");
            System.out.println();
        } else {
            System.out.println("Fondos insuficientes en la cuenta");
        }
    }

    public static void mostratCuentas(ArrayList<Cuenta> cuentas) {
        for (Cuenta Cuenta : cuentas) {
            System.out.println("Cuenta " + Cuenta.getnumCuenta() + ": " + Cuenta.getsaldo());
        }
    }
}//GestionCuentas
