public class condutor {
    private String nome;
    private String sobrenome;
    private Data dataNascimento;

    public condutor() {}

    public condutor(String nome, String sobrenome, Data dataNascimento) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public Data getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(Data dataNascimento) { this.dataNascimento = dataNascimento; }
}