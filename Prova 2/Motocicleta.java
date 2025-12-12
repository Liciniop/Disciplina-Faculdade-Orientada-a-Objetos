public class Motocicleta extends Automotor {
    private boolean sidecar;

    public Motocicleta() {}

    public Motocicleta(short ano, boolean sidecar) {
        super(TipoPropulsao.COMBUSTAO, ano);
        this.sidecar = sidecar;
    }

    public boolean isSidecar() { return sidecar; }
    public void setSidecar(boolean sidecar) { this.sidecar = sidecar; }
}




