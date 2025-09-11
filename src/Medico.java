public class Medico {
    public String Nome;
    public String Crm;
    public String Telefone;
    public String Especialidade;
    public String Senha;

    public Medico() {}

    public Medico(String nome, String crm, String telefone, String especialidade, String senha) {
        try {
            this.Nome = (nome != null && !nome.isBlank()) ? nome : "Sem Nome";
            this.Crm = (crm != null && !crm.isBlank()) ? crm : "000000";
            this.Telefone = (telefone != null && !telefone.isBlank()) ? telefone : "(00)00000-0000";
            this.Especialidade = (especialidade != null && !especialidade.isBlank()) ? especialidade : "Não informado";
            this.Senha = (senha != null && !senha.isBlank()) ? senha : "123456";
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Nome = "Sem Nome";
            this.Crm = "000000";
            this.Telefone = "(00)00000-0000";
            this.Especialidade = "Não informado";
            this.Senha = "123456";
        }
    }

    public void Acessar() {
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
        try {
            if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido!");
            Nome = nome;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            Nome = "Sem Nome";
        }
    }

    public String getCrm() {
        return Crm;
    }
    public void setCrm(String crm) {
        try {
            if (crm == null || crm.isBlank()) throw new IllegalArgumentException("CRM inválido!");
            Crm = crm;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            Crm = "000000";
        }
    }

    public String getTelefone() {
        return Telefone;
    }
    public void setTelefone(String telefone) {
        try {
            if (telefone == null || telefone.isBlank()) throw new IllegalArgumentException("Telefone inválido!");
            Telefone = telefone;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            Telefone = "(00)00000-0000";
        }
    }

    public String getEspecialidade() {
        return Especialidade;
    }
    public void setEspecialidade(String especialidade) {
        try {
            if (especialidade == null || especialidade.isBlank()) throw new IllegalArgumentException("Especialidade inválida!");
            Especialidade = especialidade;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            Especialidade = "Não informado";
        }
    }

    public String getSenha() {
        return Senha;
    }
    public void setSenha(String senha) {
        try {
            if (senha == null || senha.isBlank()) throw new IllegalArgumentException("Senha inválida!");
            Senha = senha;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            Senha = "123456";
        }
    }
}