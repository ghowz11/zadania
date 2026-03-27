public class Main {
    public static void main(String[] args) {

        KontoBankowe konto = new KontoBankowe();

        konto.wplac(500);
        konto.wyplac(200);
        konto.wyplac(400);

        System.out.println("Saldo końcowe: " + konto.getSaldo());
    }
}

