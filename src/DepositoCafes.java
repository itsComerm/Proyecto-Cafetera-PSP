import java.util.LinkedList;
import java.util.Queue;

public class DepositoCafes {

    private final Queue<Cafe> deposito = new LinkedList<>(); // ✅ Cambiado a Cafe
    private final int capacidadMaxima;

    public DepositoCafes(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public synchronized void depositar(Cafe cafe) throws InterruptedException {

        while (deposito.size() == capacidadMaxima) {
            System.out.println("[CAFETERA EN PAUSA] - El depósito está lleno.");
            wait();
        }
        deposito.add(cafe);
        System.out.println(" ");
        System.out.println("[Cafe-" + cafe.getNumero() + " PREPARADO] - En depósito: " + deposito.size() + " ☕");
        notifyAll();
    }

    public synchronized Cafe retirar(String nombreProfesor) throws InterruptedException { // ✅ Devuelve Cafe

        while (deposito.isEmpty()) {
            System.out.println("[DEPÓSITO VACÍO], " + nombreProfesor + " debe esperar.");
            wait();
        }
        Cafe cafe = deposito.poll();
        System.out.println(" ");
        System.out.println("->  " + nombreProfesor + " se ha tomado el Cafe " + cafe.getNumero() + ". Quedan: " + deposito.size() + " cafés.");
        System.out.println(" ");
        notifyAll();

        return cafe;
    }
}