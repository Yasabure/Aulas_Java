public class Recepcionista
{
    String Nome;
    String Cpf;
    String Telefone;
    String Senha;

    public Recepcionista(String nome, String cpf, String telefone, String senha)
    {
        this.Nome = nome;
        this.Cpf = cpf;
        this.Telefone = telefone;
        this.Senha = senha;
    }
    public Recepcionista(){}

    public void Consultar()
    {
        System.out.println("Nome: " + Nome + "Cpf" + Cpf + "Telefone" + Telefone + "Senha " + Senha);
    }

    public String getNome() {
        return Nome;
    }


    public void setNome(String nome) {
        this.Nome = nome;
    }
    public String getCpf() {
        return Cpf;
    }

    public void setCpf(String cpf) {
        this.Cpf = cpf;
    }
    public String getTelefone() {
        return Telefone;
    }


    public void setTelefone(String telefone) {
        this.Telefone = telefone;
    }
    public String getSenha() {
        return Senha;
    }


    public void setSenha(String senha) {
        this.Senha = senha;
    }
}