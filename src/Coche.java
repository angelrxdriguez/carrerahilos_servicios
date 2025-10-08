public class Coche extends Thread {
    String nombre;
    int distanciaRecorrida;
    int velocidadMaxima;
    int meta;

    public Coche(String nombre, int velocidadMaxima, int meta) {
        this.nombre = nombre;
        this.velocidadMaxima = velocidadMaxima;
        this.meta = meta;
        this.distanciaRecorrida= 0;
    }
    @Override
    public void run() {
        System.out.println(nombre + " ha empezado la carrera.");
        while (distanciaRecorrida < meta) {
            try {
                int tiempoEspera= (int) (Math.random() * 500);
                Thread.sleep(tiempoEspera);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            int avance = (int) (Math.random() * (velocidadMaxima + 1));
            distanciaRecorrida += avance;

            if (distanciaRecorrida >= meta) {
                distanciaRecorrida = meta;
                System.out.println(nombre + "ha llegado a la meta");
                break; //ROMPE HILO
            }

            System.out.println(nombre+" lleva recorrido: "+ distanciaRecorrida + " de " + meta);
        }
    }
    public String getNombre() {
        return nombre;
    }
    public int getDistanciaRecorrida() {
        return distanciaRecorrida;
    }
    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }
}
