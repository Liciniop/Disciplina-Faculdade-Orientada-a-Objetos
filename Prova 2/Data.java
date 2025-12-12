public class Data {
    private short ano;
    private byte mes;
    private byte dia;

    public Data() {}

    public Data(short ano, byte mes, byte dia) {
        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
    }

    public short getAno() { return ano; }
    public void setAno(short ano) { this.ano = ano; }

    public byte getMes() { return mes; }
    public void setMes(byte mes) { this.mes = mes; }

    public byte getDia() { return dia; }
    public void setDia(byte dia) { this.dia = dia; }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + ano;
    }
}