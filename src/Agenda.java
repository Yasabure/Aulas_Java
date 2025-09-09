import java.time.LocalDate;
import java.time.LocalTime;

public class Agenda {
    LocalDate Data;
    LocalTime Hora;
    Medico Medico;
    Paciente Paciente;

    public Agenda() {
    }

    public Agenda(LocalDate data, LocalTime hora, Medico medico, Paciente paciente) {
        this.Data = data;
        this.Hora = hora;
        this.Medico = medico;
        this.Paciente = paciente;
    }

    public void exibirDetalhes() {
        System.out.println("Data: " + Data);
        System.out.println("Hora: " + Hora);
        System.out.println("Médico: " + Medico.Nome + " | Especialidade: " + Medico.Especialidade);
        System.out.println("Paciente: " + Paciente.Nome + " | Idade: " + Paciente.idade);
    }
    public LocalDate getData() {
        return Data;
    }
    public void setData(LocalDate data) {
        Data = data;
    }
    public LocalTime getHora() {
        return Hora;
    }
    public void setHora(LocalTime hora) {
        Hora = hora;
    }
    public Medico getMedico() {
        return Medico;
    } 
    public void setMedico(Medico medico) {
        Medico = medico;
    }
    public Paciente getPaciente() {
        return Paciente;
    }
    public void setPaciente(Paciente paciente) {
        Paciente = paciente;
    }
}