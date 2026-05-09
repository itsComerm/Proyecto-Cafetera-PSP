import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        int capacidadDeposito = 3;
        int totalCafes = 12;

        DepositoCafes deposito = new DepositoCafes(capacidadDeposito);
        System.out.println(" ");
        System.out.println("☕ Bienvenido a Starbucks!");
        System.out.println(" ");
        Maquina nespresso = new Maquina(deposito, totalCafes);
        Profesor ana   = new Profesor("Roger",   deposito, 4);
        Profesor luis  = new Profesor("Gloria",  deposito, 4);
        Profesor marta = new Profesor("Marta", deposito, 4);
        Scanner scanner1 = new Scanner(System.in);
        System.out.println("Parece que eres el primero en llegar...");
        System.out.println(" ");
        System.out.print("Presiona Enter para iniciar la preparación de los cafés.");
        if (scanner1.nextLine() != null) {
            System.out.println(" ");
            System.out.println("Iniciando la preparación de los cafés...");
            System.out.println(" ");

        nespresso.start();
        ana.start();
        luis.start();
        marta.start();
        }
        nespresso.join();
        ana.join();
        luis.join();
        marta.join();

        System.out.println(" ");
        System.out.println("Todos los cafés han sido preparados y consumidos.");
        System.out.println("Vuelvan mañana para más cafés y quizás tambien por un donut... 🍩");
    }
}