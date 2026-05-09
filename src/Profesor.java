public class Profesor extends Thread {

    private final String nombre;
    private final DepositoCafes deposito;
    private final int maximoCafes;

    public Profesor(String nombre, DepositoCafes deposito, int cafesPorPersona) {
        this.nombre = nombre;
        this.deposito = deposito;
        this.maximoCafes = cafesPorPersona;
    }

    @Override
    public void run() {
        for (int i = 0; i < maximoCafes; i++) {
            try {
                Cafe cafe = deposito.retirar(nombre);
                Thread.sleep((long) (Math.random() * 3000)+ 2000);
                System.out.println(" ");
                System.out.println(nombre + " se ha terminado el Cafe " + cafe.getNumero());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(nombre + " interrumpido.");
            }
        }
        System.out.println(nombre + " ha consumido todos sus cafés.");
    }
}