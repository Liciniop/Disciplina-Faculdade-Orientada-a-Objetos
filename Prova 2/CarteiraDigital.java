public class CarteiraDigital {
    private condutor condutor;
    private Automotor[] veiculos;
    private Data ultimoAcesso;

    public CarteiraDigital() {}

    public CarteiraDigital(condutor condutor, Automotor[] veiculos, Data ultimoAcesso) {
        this.condutor = condutor;
        this.veiculos = veiculos;
        this.ultimoAcesso = ultimoAcesso;
    }

    public String geraDocumento() {
        return "Documento do condutor: " + condutor.getNome();
    }

    public condutor getConductor() { return condutor; }
    public void setConductor(condutor conductor) { this.condutor = condutor; }

    public Automotor[] getVeiculos() { return veiculos; }
    public void setVeiculos(Automotor[] veiculos) { this.veiculos = veiculos; }

    public Data getUltimoAcesso() { return ultimoAcesso; }
    public void setUltimoAcesso(Data ultimoAcesso) { this.ultimoAcesso = ultimoAcesso; }
}