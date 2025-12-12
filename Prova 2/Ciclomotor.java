
public class Ciclomotor extends Automotor {
    private byte quantidadeRodas;

    public Ciclomotor() {}

    public Ciclomotor(short ano, byte rodas) {
        super(TipoPropulsao.COMBUSTAO, ano);
        this.quantidadeRodas = rodas;
    }

    public byte getQuantidadeRodas() { return quantidadeRodas; }
    public void setQuantidadeRodas(byte quantidadeRodas) { this.quantidadeRodas = quantidadeRodas; }
}

