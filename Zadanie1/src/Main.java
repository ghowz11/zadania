public class Main {
    public static void main(String[] args) {

        Samochod ford = new Samochod();
        ford.marka = "Ford";
        ford.model = "Focus";
        ford.rokProdukcji = 2012;

        Samochod toyota = new Samochod();
        toyota.marka = "Toyota";
        toyota.model = "Corolla";
        toyota.rokProdukcji = 2018;

        ford.wyswietlInfo();
        toyota.wyswietlInfo();
    }
}

