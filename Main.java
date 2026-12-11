public class Main {
    public static void main(String[] args) {
        GestoreMagazzino magazzino = new GestoreMagazzino();

        // Moto dei clienti
        Moto[] motoCliente1 = {
            new Moto("AB123CD", "Mario Rossi"),
            new Moto("EF456GH", "Mario Rossi")
        };

        Moto[] motoCliente2 = {
            new Moto("IJ789KL", "Luca Bianchi"),
            new Moto("MN012OP", "Luca Bianchi")
        };

        // Creazione thread
        Cliente c1 = new Cliente("Cliente-1", magazzino, motoCliente1);
        Cliente c2 = new Cliente("Cliente-2", magazzino, motoCliente2);
        Meccanico meccanico = new Meccanico("Meccanico", magazzino, 4);  // 4 moto totali

        // Avvio
        c1.start();
        c2.start();
        meccanico.start();
    }
}
