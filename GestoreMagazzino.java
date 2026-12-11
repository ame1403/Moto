import java.util.ArrayList;
import java.util.List;

public class GestoreMagazzino {
    private Moto motoInRiparazione;          // slot singolo (capacità 1)
    private boolean libero = true;           // true = magazzino libero
    private List<Moto> storico = new ArrayList<>();  // storico moto sistemate

    // Cliente chiama questo metodo (produttore)
    public synchronized void addMoto(Moto m) throws InterruptedException {
        while (!libero) {
            System.out.println(">>> Magazzino occupato. " + Thread.currentThread().getName() + " attende...");
            wait();
        }
        motoInRiparazione = m;
        libero = false;
        System.out.println(">>> " + Thread.currentThread().getName() + " ha consegnato: " + m);
        notifyAll();
    }

    // Meccanico chiama questo metodo (consumatore)
    public synchronized Moto riparaMoto() throws InterruptedException {
        while (libero) {
            System.out.println(">>> Nessuna moto da riparare. Meccanico attende...");
            wait();
        }
        Moto daRiparare = motoInRiparazione;
        motoInRiparazione = null;
        libero = true;

        // simulazione riparazione
        System.out.println(">>> Meccanico sta riparando: " + daRiparare);
        Thread.sleep(1500);   // tempo di riparazione fittizio
        System.out.println(">>> Riparazione completata: " + daRiparare);

        storico.add(daRiparare);
        notifyAll();
        return daRiparare;
    }

    public synchronized void stampaStorico() {
        System.out.println("\n===== STORICO MOTO SISTEMATE =====");
        if (storico.isEmpty()) {
            System.out.println("Nessuna moto ancora sistemata.");
        } else {
            for (Moto m : storico) {
                System.out.println(m);
            }
        }
        System.out.println("==================================\n");
    }
}
