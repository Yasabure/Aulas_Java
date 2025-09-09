import java.time.LocalDate;
public class Exame {
    Consulta Consulta;
    LocalDate Data;
    String Descritivo;

    public Exame() {
    }

    public Exame(Consulta consulta, LocalDate data, String descritivo)
    {
        this.Consulta = consulta;
        this.Data = data;
        this.Descritivo =  descritivo;
    }

    public void Consultar()
    {
        System.out.println("Consulta: "+Consulta.Paciente.Nome+", Data:"+Data+", Descritivo:"+Descritivo );
    }
    public Consulta getConsulta() {
        return Consulta;
    }
    public void setConsulta(Consulta consulta) {
        Consulta = consulta;
    }
    public LocalDate getData() {
        return Data;
    }
    public void setData(LocalDate data) {
        Data = data;
    }
    public String getDescritivo() {
        return Descritivo;
    }public void setDescritivo(String descritivo) {
        Descritivo = descritivo;
    }

}
