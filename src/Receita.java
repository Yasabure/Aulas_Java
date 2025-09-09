import java.time.LocalDate;
public class Receita {
    Consulta Consulta;
    LocalDate Data;
    String Descritivo;

    public Receita(Consulta consulta, LocalDate data, String descritivo)
    {
        this.Consulta = consulta;
        this.Data = data;
        this.Descritivo =  descritivo;
    }
    public Receita(){}

    public void Consultar()
    {
        System.out.println("Consulta: "+Consulta.Paciente.Nome+", Data:"+Data+", Descritivo:"+Descritivo );
    }

    public Consulta getConsulta()
    {
        return Consulta;
    }

    public void setConsulta(Consulta consulta)
    {
        this.Consulta = consulta;
    }
    
    public LocalDate getData()
    {
        return Data;
    }
     
    public void setData(LocalDate data)
    {
        this.Data = data;
    }

    public String getDescritivo()
    {
        return Descritivo;
    }

    public void setDescritivo(String descritivo)
    {
        this.Descritivo = descritivo;
    }

}
