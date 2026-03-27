public class KontoBankowe {

    private double saldo = 0;

    public void wplac(double kwota) {
        if (kwota > 0) {
            saldo += kwota;
            System.out.println("Wpłacono: " + kwota);
        } else {
            System.out.println("Kwota musi być dodatnia!");
        }
    }

    public void wyplac(double kwota) {
        if (kwota > 0 && kwota <= saldo) {
            saldo -= kwota;
            System.out.println("Wypłacono: " + kwota);
        } else {
            System.out.println("Brak środków lub niepoprawna kwota!");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}

