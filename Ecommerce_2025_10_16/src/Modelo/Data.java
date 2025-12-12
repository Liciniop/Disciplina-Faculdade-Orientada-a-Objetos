package Modelo;

public class Data {
	private short ano;
	private byte mes;
	private byte dia;
	
	public Data(){
		this.ano = -1;
		this.mes = -1;
		this.dia = -1;
	}

	public Data(byte dia, byte mes, short ano){
		this.ano = ano;
		this.mes = mes;
		this.dia = dia;
	}
	
	public void setAno(short ano){
		this.ano = ano;
	}
	
	public short getAno(){
		return this.ano;
	}
	
	public void setMes(byte mes){
		this.mes = mes;
	}
	
	public byte getMes(){
		return this.mes;
	}
	
	public void setDia(byte dia){
		this.dia = dia;
	}
	
	public byte getDia(){
		return this.dia;
	}

	public String toString(){
		// https://docs.oracle.com/javase/8/docs/api/java/lang/String.html
		return String.format("%02d/%02d/%4d", this.getDia(), this.getMes(), this.getAno() );
	}
}
