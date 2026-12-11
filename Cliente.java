public class Cliente extends Thread {
    private GestoreMagazzino magazzino;
    private Moto[] motoDaConsegnare;

    public Cliente(String nome, GestoreMagazzino magazzino, Moto[] motoDaConsegnare) {
        super(nome);
        this.magazzino = magazzino;
        this.motoDaConsegnare = motoDaConsegnare;
    }

    @Override
    public void run() {
        try {
            for (Moto m : motoDaConsegnare) {
                magazzino.addMoto(m);
                Thread.sleep(800);   // tempo tra una consegna e l'altra
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
