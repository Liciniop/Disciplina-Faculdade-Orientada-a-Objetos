public class Papel {
    private float largura;
    private float altura;
    private float gramatura;

    public Papel() {}

    public Papel(float largura, float altura, float gramatura) {
        this.largura = largura;
        this.altura = altura;
        this.gramatura = gramatura;
    }

    public float getLargura() { return largura; }
    public void setLargura(float largura) { this.largura = largura; }

    public float getAltura() { return altura; }
    public void setAltura(float altura) { this.altura = altura; }

    public float getGramatura() { return gramatura; }
    public void setGramatura(float gramatura) { this.gramatura = gramatura; }
}