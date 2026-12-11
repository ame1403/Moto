public class Meccanico extends Thread {
    private GestoreMagazzino magazzino;
    private int numeroRiparazioni;

    public Meccanico(String nome, GestoreMagazzino magazzino, int numeroRiparazioni) {
        super(nome);
        this.magazzino = magazzino;
        this.numeroRiparazioni = numeroRiparazioni;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < numeroRiparazioni; i++) {
                magazzino.riparaMoto();
            }
            magazzino.stampaStorico();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
