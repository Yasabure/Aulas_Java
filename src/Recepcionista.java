public class Recepcionista {
    public String Nome;
    public String Cpf;
    public String Telefone;
    public String Senha;

    // Construtor vazio mantido sem alterações
    public Recepcionista() {}

    // Construtor com tratamento de exceções
    public Recepcionista(String nome, String cpf, String telefone, String senha) {
        try {
            this.Nome = (nome != null && !nome.isBlank()) ? nome : "Sem Nome";
            this.Cpf = (cpf != null && !cpf.isBlank()) ? cpf : "000.000.000-00";
            this.Telefone = (telefone != null && !telefone.isBlank()) ? telefone : "(00) 00000-0000";
            this.Senha = (senha != null && !senha.isBlank()) ? senha : "123456";
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Nome = "Sem Nome";
            this.Cpf = "000.000.000-00";
            this.Telefone = "(00) 00000-0000";
            this.Senha = "123456";
        }
    }

    public void Consultar() {
        System.out.println("Nome: " + Nome +
                           " | Cpf: " + Cpf +
                           " | Telefone: " + Telefone +
                           " | Senha: " + Senha);
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        try {
            if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido!");
            this.Nome = nome;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Nome = "Sem Nome";
        }
    }

    public String getCpf() {
        return Cpf;
    }

    public void setCpf(String cpf) {
        try {
            if (cpf == null || cpf.isBlank()) throw new IllegalArgumentException("Cpf inválido!");
            this.Cpf = cpf;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Cpf = "000.000.000-00";
        }
    }

    public String getTelefone() {
        return Telefone;
    }

    public void setTelefone(String telefone) {
        try {
            if (telefone == null || telefone.isBlank()) throw new IllegalArgumentException("Telefone inválido!");
            this.Telefone = telefone;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Telefone = "(00) 00000-0000";
        }
    }

    public String getSenha() {
        return Senha;
    }

    public void setSenha(String senha) {
        try {
            if (senha == null || senha.isBlank()) throw new IllegalArgumentException("Senha inválida!");
            this.Senha = senha;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Senha = "123456";
        }
    }
}