public class Automotor {
   
    private short anoFabricacao;
    private TipoPropulsao tipoPropulsao;

    public Automotor() {}

    public Automotor(TipoPropulsao tipoPropulsao, short anoFabricacao) {
        this.tipoPropulsao = tipoPropulsao;
        this.anoFabricacao = anoFabricacao;
    }

    public TipoPropulsao getTipoPropulsao() { return tipoPropulsao; }
    public void setTipoPropulsao(TipoPropulsao tipoPropulsao) { this.tipoPropulsao = tipoPropulsao; }

    public short getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(short anoFabricacao) { this.anoFabricacao = anoFabricacao; }
}