
package hilo;

public class heredaThread extends Thread {
    public heredaThread (String nombre) {
        super(nombre);
    }
    
    @Override
    public void run() {
        for(int i = 0; i < 5; i++) {
            System.out.println("Iteracion " + (i + 1) + " de " + getName());
        }
        System.out.println("Termina el " + getName());
    }
    
    public static void main(String[] args) {
        new heredaThread("Primer hilo").start();
        new heredaThread("Segundo hilo").start();
        System.out.println("Termina el hilo principal");
    }
}