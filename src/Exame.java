import java.time.LocalDate;

public class Exame {
    public Consulta Consulta;
    public LocalDate Data;
    public String Descritivo;

    public Exame() {}

    public Exame(Consulta consulta, LocalDate data, String descritivo) {
        try {
            this.Consulta = (consulta != null) ? consulta : new Consulta();
            this.Data = (data != null) ? data : LocalDate.now();
            this.Descritivo = (descritivo != null && !descritivo.isBlank()) ? descritivo : "Sem descrição";
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos: " + e.getMessage());
            this.Consulta = new Consulta();
            this.Data = LocalDate.now();
            this.Descritivo = "Sem descrição";
        }
    }

    public void Consultar() {
        System.out.println("Consulta: " + (Consulta.Paciente != null ? Consulta.Paciente.Nome : "Paciente não definido")
                           + ", Data: " + Data
                           + ", Descritivo: " + Descritivo);
    }

    public Consulta getConsulta() { return Consulta; }
    public void setConsulta(Consulta consulta) {
        try {
            if (consulta == null) throw new IllegalArgumentException("Consulta inválida!");
            Consulta = consulta;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos");
            Consulta = new Consulta();
        }
    }

    public LocalDate getData() { return Data; }
    public void setData(LocalDate data) {
        try {
            if (data == null) throw new IllegalArgumentException("Data inválida!");
            Data = data;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos");
            Data = LocalDate.now();
        }
    }

    public String getDescritivo() { return Descritivo; }
    public void setDescritivo(String descritivo) {
        try {
            if (descritivo == null || descritivo.isBlank()) throw new IllegalArgumentException("Descritivo inválido!");
            Descritivo = descritivo;
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos");
            Descritivo = "Sem descrição";
        }
    }
}