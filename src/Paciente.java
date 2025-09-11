public class Paciente {
    public String Nome;
    public String Cpf;
    public String Telefone;
    public String Genero;
    public int idade;

    public Paciente() {}

    public Paciente(String nome, String cpf, String telefone, String genero, int idade) {
        try {
            this.Nome = (nome != null && !nome.isBlank()) ? nome : "Sem Nome";
            this.Cpf = (cpf != null && !cpf.isBlank()) ? cpf : "000.000.000-00";
            this.Telefone = (telefone != null && !telefone.isBlank()) ? telefone : "(00) 00000-0000";
            this.Genero = (genero != null && !genero.isBlank()) ? genero : "Não informado";
            this.idade = (idade >= 0 && idade <= 120) ? idade : 0;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Nome = "Sem Nome";
            this.Cpf = "000.000.000-00";
            this.Telefone = "(00) 00000-0000";
            this.Genero = "Não informado";
            this.idade = 0;
        }
    }

    public void Consultar() {
        System.out.println("Nome: " + Nome +
                           ", Cpf: " + Cpf +
                           ", Telefone: " + Telefone +
                           ", Genero: " + Genero +
                           ", Idade: " + idade);
    }

    public void cadastrar(String nome, String cpf, String telefone, String genero, int idade) {
        try {
            this.Nome = (nome != null && !nome.isBlank()) ? nome : "Sem Nome";
            this.Cpf = (cpf != null && !cpf.isBlank()) ? cpf : "000.000.000-00";
            this.Telefone = (telefone != null && !telefone.isBlank()) ? telefone : "(00) 00000-0000";
            this.Genero = (genero != null && !genero.isBlank()) ? genero : "Não informado";
            this.idade = (idade >= 0 && idade <= 120) ? idade : 0;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Nome = "Sem Nome";
            this.Cpf = "000.000.000-00";
            this.Telefone = "(00) 00000-0000";
            this.Genero = "Não informado";
            this.idade = 0;
        }
    }

    // Getters e Setters com proteção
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

    public String getGenero() {
        return Genero;
    }
    public void setGenero(String genero) {
        try {
            if (genero == null || genero.isBlank()) throw new IllegalArgumentException("Gênero inválido!");
            this.Genero = genero;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Genero = "Não informado";
        }
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        try {
            if (idade < 0 || idade > 120) throw new IllegalArgumentException("Idade inválida!");
            this.idade = idade;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.idade = 0;
        }
    }
}
