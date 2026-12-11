public class Moto {
    private String targa;
    private String proprietario;

    public Moto(String targa, String proprietario) {
        this.targa = targa;
        this.proprietario = proprietario;
    }

    public String getTarga() {
        return targa;
    }

    public String getProprietario() {
        return proprietario;
    }

    @Override
    public String toString() {
        return "Moto [targa=" + targa + ", proprietario=" + proprietario + "]";
    }
}
