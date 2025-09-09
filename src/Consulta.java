import java.time.LocalDate;
import java.time.LocalTime;

public class Consulta{
    LocalDate Data;
    LocalTime Hora;
    Medico Medico;
    Paciente Paciente;
    String Motivo;
    String Historico;

    public Consulta() {
    }

    public Consulta(LocalDate data, LocalTime hora, Medico medico, Paciente paciente, String motivo, String historico)
    {
        this.Data = data;
        this.Hora = hora;
        this.Medico = medico;
        this.Paciente = paciente;
        this.Motivo = motivo;
        this.Historico = historico;
    }

    public void Consultar()
    {
        System.out.println("Data: "+ Data+", Hora: "+ Hora+", Medico: "+ Medico.Nome+", Paciente: "+Paciente.Nome+", Motivo: "+Motivo+", Histórico: "+ Historico);
    }
    public LocalDate getData() {
        return Data;
    }
    public void setData(LocalDate data) {
        Data = data;
    }
    public String getHistorico() {
        return Historico;
    }
    public void setHistorico(String historico) {
        Historico = historico;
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
    public String getMotivo() {
        return Motivo;
    }
    public void setMotivo(String motivo) {
        Motivo = motivo;
    }
    public Paciente getPaciente() {
        return Paciente;
    }
    public void setPaciente(Paciente paciente) {
        Paciente = paciente;
    }
}