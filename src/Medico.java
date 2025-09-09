public class Medico {
    String Nome;
    String Crm;
    String Telefone;
    String Especialidade;
    String Senha;

    public Medico() {
    }
    public Medico(String nome, String crm, String telefone, String especialidade, String senha) {
        this.Nome = nome;
        this.Crm = crm;
        this.Telefone = telefone;
        this.Especialidade = especialidade;
        this.Senha = senha;
    }
    public void Acessar()
    {
        System.out.println("Nome: " + Nome +
                           ", Crm: " + Crm +
                           ", Telefone: " + Telefone +
                           ", Especialidade: " + Especialidade +
                           ", Senha: " + Senha);
    }
    public String getNome() {
        return Nome;
    }
    public void setNome(String nome) {
        Nome = nome;
    }public String getCrm() {
        return Crm;
    }
    public void setCrm(String crm) {
        Crm = crm;
    }
    public String getTelefone() {
        return Telefone;
    }
    public void setTelefone(String telefone) {
        Telefone = telefone;
    }
    public String getEspecialidade() {
        return Especialidade;
    }
    public void setEspecialidade(String especialidade) {
        Especialidade = especialidade;
    }
    public String getSenha() {
        return Senha;
    }
    public void setSenha(String senha) {
        Senha = senha;
    }
}
