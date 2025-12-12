public class AutomotorCombustao extends Automotor {
    private TipoCombustivel tipoCombustivel;
    private float cilindrada;
    
    private Data dataEmplacamento2;
    private Data dataEmplacamento1;

    public AutomotorCombustao() {}

    public AutomotorCombustao(
            TipoPropulsao tipoPropulsao,
            short anoFabricacao,            
            TipoCombustivel tipoCombustivel,
            float cilindrada,
            Data dataEmplacamento1,
            Data dataEmplacamento2) {

        super(tipoPropulsao, anoFabricacao);
        this.tipoCombustivel = tipoCombustivel;
        this.cilindrada = cilindrada;
        this.dataEmplacamento1 = dataEmplacamento1;
        this.dataEmplacamento2 = dataEmplacamento2;
    }

    public boolean ligar() { return true; }
    public boolean desligar() { return true; }

    public TipoCombustivel getTipoCombustivel() { return tipoCombustivel; }
    public void setTipoCombustivel(TipoCombustivel tipoCombustivel) { this.tipoCombustivel = tipoCombustivel; }

    public float getCilindrada() { return cilindrada; }
    public void setCilindrada(float cilindrada) { this.cilindrada = cilindrada; }

    public Data getDataEmplacamento1() { return dataEmplacamento1; }
    public void setDataEmplacamento1(Data dataEmplacamento1) { this.dataEmplacamento1 = dataEmplacamento1; }

    public Data getDataEmplacamento2() { return dataEmplacamento2; }
    public void setDataEmplacamento2(Data dataEmplacamento2) { this.dataEmplacamento2 = dataEmplacamento2; }
}
