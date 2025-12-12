public class Main {
    public static void main(String[] args) {

        condutor cond = new condutor("licinio", "x-x", new Data((short)1990, (byte)5, (byte)20));

        Automotor veiculos[] = {
                new Motocicleta((short)2004, false),
                new Automovel((short)2004, (byte)4, (byte)5, TipoDirecao.ELETRICA)
        };

        CarteiraDigital carteira = new CarteiraDigital(cond, veiculos, new Data((short)2024, (byte)1, (byte)10));

        Impressora imp = new Impressora("professor", "");

        Papel papel = new Papel(1.1f, 2f, 3f);

        imp.imprimeDocumento(papel, carteira.geraDocumento());
    }
}