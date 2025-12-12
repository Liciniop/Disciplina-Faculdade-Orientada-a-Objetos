public class Automovel extends Automotor {
    private byte quantidadePortas;
    private byte quantidadePassageiros;
    private TipoDirecao tipoDirecao;

    public Automovel() {}

    public Automovel(short anoFabricacao, byte portas, byte passageiros, TipoDirecao tipoDirecao) {
        super(TipoPropulsao.COMBUSTAO, anoFabricacao);
        this.quantidadePortas = portas;
        this.quantidadePassageiros = passageiros;
        this.tipoDirecao = tipoDirecao;
    }

    public byte getQuantidadePortas() { return quantidadePortas; }
    public void setQuantidadePortas(byte quantidadePortas) { this.quantidadePortas = quantidadePortas; }

    public byte getQuantidadePassageiros() { return quantidadePassageiros; }
    public void setQuantidadePassageiros(byte quantidadePassageiros) { this.quantidadePassageiros = quantidadePassageiros; }

    public TipoDirecao getTipoDirecao() { return tipoDirecao; }
    public void setTipoDirecao(TipoDirecao tipoDirecao) { this.tipoDirecao = tipoDirecao; }
}
