import java.util.Scanner;

import javax.swing.JOptionPane;

import Modelo.Data;
import Modelo.Telefone;

public class Main {
	public static void main(String[] args) {
		boolean opcaoScanner = false;
		boolean opcaoJOptionPaneSimples = false; 
		
		if( opcaoScanner ) {
			// https://docs.oracle.com/javase/8/docs/api/java/util/Scanner.html
			Scanner sc = new Scanner(System.in);
			System.out.print( "Digite o dia do mes:" );
			byte dia = sc.nextByte();
			System.out.print( "Digite o mes do ano:" );
			byte mes = sc.nextByte();
			System.out.print( "Digite o ano com 4 digitos:" );
			short ano = sc.nextShort();
			Data data = new Data();
			data.setDia( dia );
			data.setMes( mes );
			data.setAno( ano );
			System.out.println( "A data digitada foi: " + data.toString() + "\r\n" );
			
			System.out.print( "Digite o DDD do telefone:" );
			String dddTel = sc.next();
			System.out.print( "Digite o numero do telefone:" );
			String numTel = sc.next();
			Telefone telefone = new Telefone();
			telefone.setDdd( dddTel );
			telefone.setNumero( numTel );
			System.out.print( "O telefone digitado foi: " + telefone.toString() + "\r\n" );
			
			sc.close();
		}
		else {
			// https://docs.oracle.com/javase/7/docs/api/javax/swing/JOptionPane.html
			String dia = JOptionPane.showInputDialog("Qual o dia do mes?");
			String mes = JOptionPane.showInputDialog("Qual o mes do ano?");
			String ano = JOptionPane.showInputDialog("Qual o ano com 4 digitos:" );
			Data data = new Data();
			data.setDia( Byte.parseByte(dia) );
			data.setMes( Byte.parseByte(mes) );
			data.setAno( Short.parseShort(ano) );
			String message = "A data digitada foi: " + data.toString();
			if( opcaoJOptionPaneSimples ) {
				JOptionPane.showMessageDialog(null, message);
			}
			else {
				String title = "Resposta";
				//int messageType = JOptionPane.ERROR_MESSAGE;
				int messageType = JOptionPane.INFORMATION_MESSAGE;
				//int messageType = JOptionPane.WARNING_MESSAGE;
				//int messageType = JOptionPane.QUESTION_MESSAGE;
				//int messageType = JOptionPane.PLAIN_MESSAGE;
				JOptionPane.showMessageDialog(null, message, title, messageType);
			}
			
			
			String dddTel = JOptionPane.showInputDialog("Qual o DDD do telefone?");
			String numTel = JOptionPane.showInputDialog("Qual o numero do telefone?");
			Telefone telefone = new Telefone();
			telefone.setDdd( dddTel );
			telefone.setNumero( numTel );
			message = "O telefone digitado foi: " + telefone.toString();
			if( opcaoJOptionPaneSimples ) {
				JOptionPane.showMessageDialog(null, message);
			}
			else {
				String title = "Resposta";
				int messageType = JOptionPane.INFORMATION_MESSAGE;
				JOptionPane.showMessageDialog(null, message, title, messageType);
			}
		}
	}
}
