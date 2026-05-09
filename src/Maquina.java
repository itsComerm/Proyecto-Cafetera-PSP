public class Maquina extends Thread {

    private final DepositoCafes deposito;
    private final int totalCafes;

    public Maquina(DepositoCafes deposito, int totalCafes) {
        this.deposito = deposito;
        this.totalCafes = totalCafes;
    }

    @Override
    public void run() {
        for (int i = 1; i <= totalCafes; i++) {
            try {
                Thread.sleep((long) (Math.random() * 1000)+500);
                deposito.depositar(new Cafe(i));;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Máquina interrumpida.");
            }
        }
        System.out.println("La máquina ha terminado de producir todos los cafés.");
    }
}