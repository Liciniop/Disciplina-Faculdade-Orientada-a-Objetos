import Modelo.Data;
import Modelo.Endereco;
import Modelo.EstadoCivil;
import Modelo.PessoaFisica;
import Modelo.PessoaJuridica;
import Modelo.Sexo;
import Modelo.Telefone;

public class BasicTests{
    public BasicTests(){
        Data dataNascimento = new Data();
        dataNascimento.setDia( (byte)12 );
        dataNascimento.setMes( (byte)7 );
        dataNascimento.setAno( (short)1979 );
        System.out.println( dataNascimento.toString() );

        System.out.println( avaliacao("Dia data nascimento? ", dataNascimento.getDia(), 12) );
        System.out.println( avaliacao("Mes data nascimento? ", dataNascimento.getMes(), 7) );
        System.out.println( avaliacao("Ano data nascimento? ", dataNascimento.getAno(), 1979) );
        System.out.println( "" );
        
        Endereco endereco = new Endereco();
        endereco.setEndereco( "Rua Florida" );
		endereco.setNumero( "S/N" );
		endereco.setComplemento( "Casa fundos" );
		endereco.setBairro( "Arapongas" );
		endereco.setCidade( "Rio dos Cedros" );
		endereco.setEstado( "Santa Catarina" );
		endereco.setPais("Brasil" );
        System.out.println( endereco.toString() );

        System.out.println( avaliacao("Endereco? ",    endereco.getEndereco(), "Rua Florida") );
		System.out.println( avaliacao("Numero? ",      endereco.getNumero(), "S/N") );
		System.out.println( avaliacao("Complemento? ", endereco.getComplemento(), "Casa fundos") );
		System.out.println( avaliacao("Bairro? ",      endereco.getBairro(), "Arapongas") );
		System.out.println( avaliacao("Cidade? ",      endereco.getCidade(), "Rio dos Cedros") );
		System.out.println( avaliacao("Estado? ",      endereco.getEstado(), "Santa Catarina") );
		System.out.println( avaliacao("Pais? ",        endereco.getPais(), "Brasil") );
        System.out.println( "" );

        Telefone telefone = new Telefone();
        telefone.setDdd( "47" );
		telefone.setNumero( "9.9999-9999" );
        System.out.println( telefone.toString() );

        System.out.println( avaliacao("DDD? ",    telefone.getDdd(), "47") );
		System.out.println( avaliacao("Numero? ", telefone.getNumero(), "9.9999-9999") );
        System.out.println( "" );

        PessoaFisica pessoaFisica = new PessoaFisica();
        pessoaFisica.setNome( "Everton" );
        pessoaFisica.setSobrenome( "Rodrigues" );
		pessoaFisica.setDataNascimento( dataNascimento );
		pessoaFisica.setSexo( Sexo.MASCULINO );
		pessoaFisica.setEstadoCivil( EstadoCivil.CASADO );
        pessoaFisica.setCpf( "12345678909" );
        pessoaFisica.setEndereco( endereco );
		pessoaFisica.setTelefone( telefone );
		pessoaFisica.setEmail( "teste@teste.com.br" );
		pessoaFisica.setPontuacao( 0.7f );
		pessoaFisica.setFoto( "vazia" );
		pessoaFisica.setObservacoes( "Cliente ainda em avaliacao" );
        System.out.println( pessoaFisica.toString() );
        
        System.out.println( avaliacao("Nome? ", pessoaFisica.getNome(), "Everton") );
        System.out.println( avaliacao("Sobrenome? ", pessoaFisica.getSobrenome(), "Rodrigues") );
		System.out.println( avaliacao("DataNascimento? ", pessoaFisica.getDataNascimento().toString(), "12/07/1979") );
		System.out.println( avaliacao("Sexo? ", pessoaFisica.getSexo().name(), "MASCULINO") );
		System.out.println( avaliacao("EstadoCivil? ", pessoaFisica.getEstadoCivil().name(), "CASADO") );
        System.out.println( avaliacao("CPF? ", pessoaFisica.getCpf(), "12345678909") );
		System.out.println( "CPF valido? " + (PessoaFisica.validaCpf(pessoaFisica.getCpf())?"SIM":"NAO") );
        System.out.println( avaliacao("Endereco? ", pessoaFisica.getEndereco().getEndereco(), "Rua Florida") );
		System.out.println( avaliacao("Telefone? ", pessoaFisica.getTelefone().toString(), "(47) 9.9999-9999") );
		System.out.println( avaliacao("Email? ", pessoaFisica.getEmail(), "teste@teste.com.br") );
		System.out.println( avaliacao("Pontuacao? ", pessoaFisica.getPontuacao(), 0.7f) );
		System.out.println( avaliacao("Foto? ", pessoaFisica.getFoto(), "vazia") );
		System.out.println( avaliacao("Observacoes? ", pessoaFisica.getObservacoes(), "Cliente ainda em avaliacao") );
        System.out.println( "" );

        PessoaJuridica pessoaJuridica = new PessoaJuridica();
        pessoaJuridica.setNome( "SOCIEDADE EDUCACIONAL LEONARDO DA VINCI LTDA" );
		pessoaJuridica.setNomeFantasia( "UNIASSELVI" );
		//pessoaJuridica.setRazaoSocial( "SOCIEDADE EDUCACIONAL LEONARDO DA VINCI LTDA" );
		pessoaJuridica.setRamoAtividade( "Educação superior - graduação e pós-graduação" );
        pessoaJuridica.setCnae( "8532500" );
		//pessoaJuridica.setCnpj( "01894432000156" );
		pessoaJuridica.setCnpj( "11444777000161" ); // para teste
		Endereco enderecoUniasselvi = new Endereco();
		enderecoUniasselvi.setEndereco( "Rua Dr. Pedro Zimmermann" );
		enderecoUniasselvi.setNumero( "385" );
		enderecoUniasselvi.setComplemento( "" );
		enderecoUniasselvi.setBairro( "Salto do Norte" );
		enderecoUniasselvi.setCidade( "Blumenau" );
		enderecoUniasselvi.setEstado( "Santa Catarina" );
		enderecoUniasselvi.setPais( "Brasil" );
		pessoaJuridica.setEndereco( enderecoUniasselvi );
		Telefone telefoneUniasselvi = new Telefone();
		telefoneUniasselvi.setDdd( "" );
		telefoneUniasselvi.setNumero( "08007299009" );
		pessoaJuridica.setTelefone( telefoneUniasselvi );
		pessoaJuridica.setEmail( "contato@uniasselvi.com.br" );
		pessoaJuridica.setPontuacao( 1.0f );
		pessoaJuridica.setFoto( "Sem foto" );
		pessoaJuridica.setObservacoes( "Estimulo ao estudo e aplicação" );
		System.out.println( pessoaJuridica.toString() );
		
		System.out.println( avaliacao("Nome? ", pessoaJuridica.getNome(), "SOCIEDADE EDUCACIONAL LEONARDO DA VINCI LTDA") );
        System.out.println( avaliacao("NomeFantasia? ", pessoaJuridica.getNomeFantasia(), "UNIASSELVI") );
        System.out.println( avaliacao("RamoAtividade? ", pessoaJuridica.getRamoAtividade(), "Educação superior - graduação e pós-graduação") );
        System.out.println( avaliacao("CNAE? ", pessoaJuridica.getCnae(), "8532500") );
        //System.out.println( avaliacao("CNPJ? ", pessoaJuridica.getCnpj(), "01894432000156") );
        System.out.println( avaliacao("CNPJ? ", pessoaJuridica.getCnpj(), "11444777000161") ); // para teste
		System.out.println( "CNPJ valido? " + (PessoaJuridica.validaCnpj(pessoaJuridica.getCnpj())?"SIM":"NAO") );
        System.out.println( avaliacao("Endereco? ", pessoaJuridica.getEndereco().getEndereco(), "Rua Dr. Pedro Zimmermann") );
		System.out.println( avaliacao("Telefone? ", pessoaJuridica.getTelefone().toString(), "() 08007299009") );
		System.out.println( avaliacao("Email? ", pessoaJuridica.getEmail(), "contato@uniasselvi.com.br") );
		System.out.println( avaliacao("Pontuacao? ", pessoaJuridica.getPontuacao(), 1.0f) );
		System.out.println( avaliacao("Foto? ", pessoaJuridica.getFoto(), "Sem foto") );
		System.out.println( avaliacao("Observacoes? ", pessoaJuridica.getObservacoes(), "Estimulo ao estudo e aplicação") );
        System.out.println( "" );
    }

    public String avaliacao( String texto, int valor1, int valor2 ){
        if( valor1 == valor2 ){
            return texto + "Sucesso";
        }
        else{
            return texto + "Falha";
        }
    }

    public String avaliacao( String texto, double valor1, double valor2 ){
        if( valor1 == valor2 ){
            return texto + "Sucesso";
        }
        else{
            return texto + "Falha";
        }
    }

    public String avaliacao( String texto, String valor1, String valor2 ){
        // https://docs.oracle.com/javase/8/docs/api/java/lang/String.html
        if( valor1.equals(valor2) ){
            return texto + "Sucesso";
        }
        else{
            return texto + "Falha";
        }
    }

    public static void main(String[] args){
        BasicTests tests = new BasicTests();
    }
}