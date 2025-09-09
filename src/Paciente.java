
public class Paciente
{
    String Nome;
    String Cpf;
    String Telefone;
    String Genero;
    int idade;

    public Paciente() {
    }
    public Paciente(String nome, String cpf, String telefone, String genero, int idade) {
        Nome = nome;
        Cpf = cpf;
        Telefone = telefone;
        Genero = genero;
        this.idade = idade;
    }
    public void Consultar()
    {
        System.out.println("Nome: " + Nome +
                           ", Cpf: " + Cpf +
                           ", Telefone: " + Telefone +
                           ", Genero: " + Genero +
                           ", Idade: " + idade);
    }
     public void cadastrar(String nome, String cpf, String telefone, String genero, int idade) {
        this.Nome = nome;
        this.Cpf = cpf;
        this.Telefone = telefone;
        this.Genero = genero;
        this.idade = idade;
    }

    public String getNome() {
        return Nome;
    }
    public void setNome(String nome) {
        Nome = nome;
    }
    public String getCpf() {
        return Cpf;
    }
    public void setCpf(String cpf) {
        Cpf = cpf;
    }
    public String getGenero() {
        return Genero;
    }
    public void setGenero(String genero) {
        Genero = genero;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public String getTelefone() {
        return Telefone;
    }
    public void setTelefone(String telefone) {
        Telefone = telefone;
    }
}
