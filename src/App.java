import java.time.LocalDate;
import java.time.LocalTime;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Paciente Paciente = new Paciente();
        Paciente.cadastrar("Leonardo","44444444444", "11982716774", "Masculino", 20);
        Paciente.Consultar();

        Medico medico = new Medico("Bruno", "Crm", "Telefone","Nenhuma", "1234Senha");
        medico.Acessar();

        Agenda agenda = new Agenda(LocalDate.of(2025, 8, 28), LocalTime.of(19, 30), medico, Paciente);
        agenda.exibirDetalhes();

        Consulta Consulta = new Consulta(LocalDate.of(2025, 8, 28), LocalTime.of(19,30, 0), medico, Paciente, "Burrice", "Reprovou");
        Consulta.Consultar();

        Exame Exame = new Exame(Consulta, LocalDate.of(2025, 8, 28), "Urologia");
        Exame.Consultar();

        Receita Receita = new Receita(Consulta, LocalDate.of(2025, 8, 28), "Dores De Cabeça");
        Receita.Consultar();
    }
}
