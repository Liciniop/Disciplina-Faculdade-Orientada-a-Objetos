public class Impressora {
    private String modelo;
    private String empresa;

    public Impressora() {}

    public Impressora(String modelo, String empresa) {
        this.modelo = modelo;
        this.empresa = empresa;
    }

    public boolean imprimeDocumento(Papel papel, String documento) {
        System.out.println("Imprimindo na impressora " + modelo);
        System.out.println("Papel: " + papel.getLargura() + "x" + papel.getAltura());
        System.out.println("Conteúdo: " + documento);
        return true;
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }
}

