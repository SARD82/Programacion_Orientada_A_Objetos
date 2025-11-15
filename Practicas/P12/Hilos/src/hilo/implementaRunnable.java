
package hilo;

public class implementaRunnable implements Runnable {

    public void run() {
        for(int i = 0; i < 5; i++) {
            System.out.println("Iteracion " + (i + 1) + " de " + Thread.currentThread().getName());
        }
        System.out.println("Termina el " + Thread.currentThread().getName());
    }
    
    public static void main(String args[]) {
        new Thread(new implementaRunnable (), "Primer hilo").start();
        new Thread(new implementaRunnable (), "Segundo hilo").start();
        System.out.println("Termina el hilo principal");
    }
}
