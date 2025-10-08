public class Main {
    public static void main(String[] args) {
        final int META = 1000;
        Coche c1 = new Coche("RAYO", 40, META);
        Coche c2 = new Coche("ELEFANTETELEPATADEGUERRA", 50, META);
        Coche c3 = new Coche("ALCANTARILLA", 35, META);
        Coche c4 = new Coche("ACREDITACION", 45, META);
        c1.start();
        c2.start();
        c3.start();
        c4.start();
    }
}
