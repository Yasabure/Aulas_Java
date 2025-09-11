import java.time.LocalDate;
import java.time.LocalTime;

public class Consulta {
    public LocalDate Data;
    public LocalTime Hora;
    public Medico Medico;
    public Paciente Paciente;
    public String Motivo;
    public String Historico;

    public Consulta() {}

    public Consulta(LocalDate data, LocalTime hora, Medico medico, Paciente paciente, String motivo, String historico) {
        try {
            this.Data = (data != null) ? data : LocalDate.now();
            this.Hora = (hora != null) ? hora : LocalTime.now();
            this.Medico = (medico != null) ? medico : new Medico();
            this.Paciente = (paciente != null) ? paciente : new Paciente();
            this.Motivo = (motivo != null && !motivo.isBlank()) ? motivo : "Não informado";
            this.Historico = (historico != null && !historico.isBlank()) ? historico : "Sem histórico";
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos");
            this.Data = LocalDate.now();
            this.Hora = LocalTime.now();
            this.Medico = new Medico();
            this.Paciente = new Paciente();
            this.Motivo = "Não informado";
            this.Historico = "Sem histórico";
        }
    }

    public void Consultar() {
        System.out.println("Data: " + Data
                           + ", Hora: " + Hora
                           + ", Medico: " + (Medico != null ? Medico.Nome : "Não definido")
                           + ", Paciente: " + (Paciente != null ? Paciente.Nome : "Não definido")
                           + ", Motivo: " + Motivo
                           + ", Histórico: " + Historico);
    }

    public LocalDate getData() { return Data; }
    public void setData(LocalDate data) {
        try { if (data == null) throw new IllegalArgumentException(); Data = data; }
        catch (Exception e) { System.out.println("Ocorreu uma exceção - Valores Padrões definidos"); Data = LocalDate.now(); }
    }

    public LocalTime getHora() { return Hora; }
    public void setHora(LocalTime hora) {
        try { if (hora == null) throw new IllegalArgumentException(); Hora = hora; }
        catch (Exception e) { System.out.println("Ocorreu uma exceção - Valores Padrões definidos"); Hora = LocalTime.now(); }
    }

    public Medico getMedico() { return Medico; }
    public void setMedico(Medico medico) {
        try { if (medico == null) throw new IllegalArgumentException(); Medico = medico; }
        catch (Exception e) { System.out.println("Ocorreu uma exceção - Valores Padrões definidos"); Medico = new Medico(); }
    }

    public Paciente getPaciente() { return Paciente; }
    public void setPaciente(Paciente paciente) {
        try { if (paciente == null) throw new IllegalArgumentException(); Paciente = paciente; }
        catch (Exception e) { System.out.println("Ocorreu uma exceção - Valores Padrões definidos"); Paciente = new Paciente(); }
    }

    public String getMotivo() { return Motivo; }
    public void setMotivo(String motivo) {
        try { if (motivo == null || motivo.isBlank()) throw new IllegalArgumentException(); Motivo = motivo; }
        catch (Exception e) { System.out.println("Ocorreu uma exceção - Valores Padrões definidos"); Motivo = "Não informado"; }
    }

    public String getHistorico() { return Historico; }
    public void setHistorico(String historico) {
        try { if (historico == null || historico.isBlank()) throw new IllegalArgumentException(); Historico = historico; }
        catch (Exception e) { System.out.println("Ocorreu uma exceção - Valores Padrões definidos"); Historico = "Sem histórico"; }
    }
}