import java.time.LocalDate;
import java.time.LocalTime;

public class Agenda {
    public LocalDate Data;
    public LocalTime Hora;
    public Medico Medico;
    public Paciente Paciente;

    public Agenda() {}

    public Agenda(LocalDate data, LocalTime hora, Medico medico, Paciente paciente) {
        try {
            this.Data = (data != null) ? data : LocalDate.now();
            this.Hora = (hora != null) ? hora : LocalTime.now();
            this.Medico = (medico != null) ? medico : new Medico();
            this.Paciente = (paciente != null) ? paciente : new Paciente();
        } catch (Exception e) {
            System.out.println("Ocorreu uma exceção - Valores Padrões definidos");
            this.Data = LocalDate.now();
            this.Hora = LocalTime.now();
            this.Medico = new Medico();
            this.Paciente = new Paciente();
        }
    }

    public void exibirDetalhes() {
        System.out.println("Data: " + Data);
        System.out.println("Hora: " + Hora);
        System.out.println("Médico: " + (Medico != null ? Medico.Nome : "Não definido")
                           + " | Especialidade: " + (Medico != null ? Medico.Especialidade : "Não definido"));
        System.out.println("Paciente: " + (Paciente != null ? Paciente.Nome : "Não definido")
                           + " | Idade: " + (Paciente != null ? Paciente.idade : "Não definida"));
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
}