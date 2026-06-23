import java.util.Scanner;

// Fernanda Cristina Oliveira Pinheiro - Letícia Amaral Xavier
// Exercício 2: Crie a classe ConsultaAgendada conforme especificado

public class ConsultaAgendada {

    // =========================
    // ATRIBUTOS

    private Data data;
    private Hora hora;
    private String nomePaciente;
    private static int quantidade = 0;
    private String nomeMedico;

    private final Scanner entrada = new Scanner(System.in);

    // =========================
    // CONSTRUTOR VAZIO

    public ConsultaAgendada() {
        this.setData();
        this.setHora();
        this.setNomePaciente();
        this.setNomeMedico();

        quantidade++;
    }

    // =========================
    // CONSTRUTOR COM PARÂMETROS

    public ConsultaAgendada(int h, int mi, int s, int d, int m, int a, String p, String medico) {
        this.setData(d, m, a);
        this.setHora(h, mi, s);
        this.setNomePaciente(p);
        this.setNomeMedico(medico);

        quantidade++;
    }

    // =========================
    // CONSTRUTOR COM OBJETOS DATA E HORA

    public ConsultaAgendada(Data d, Hora h, String p, String medico) {
        this.data = new Data(
                d.getDia(),
                d.getMes(),
                d.getAno()
        );

        this.hora = new Hora(
                h.getHor(),
                h.getMin(),
                h.getSeg()
        );

        this.setNomePaciente(p);
        this.setNomeMedico(medico);

        quantidade++;
    }

    // =========================
    // SETTERS COM PARÂMETROS

    public void setData(int d, int m, int a) {
        this.data = new Data(d, m, a);
    }

    public void setHora(int h, int mi, int s) {
        this.hora = new Hora(h, mi, s);
    }

    public void setNomePaciente(String p) {
        this.nomePaciente = p;
    }

    public void setNomeMedico(String m) {
        this.nomeMedico = m;
    }

    // =========================
    // SETTERS SEM PARÂMETROS

    public void setData() {
        this.data = new Data();
    }

    public void setHora() {
        this.hora = new Hora();
    }

    public void setNomePaciente() {
        entrada.nextLine();
        System.out.print("Digite o nome do paciente: ");
        this.nomePaciente = entrada.nextLine();
    }

    public void setNomeMedico() {
        System.out.print("Digite o nome do médico: ");
        this.nomeMedico = entrada.nextLine();
    }

    // =========================
    // GETTERS

    public int getAmostra() {
        return quantidade;
    }

    public String getData() {
        return String.format("%02d/%02d/%02d",
                this.data.getDia(),
                this.data.getMes(),
                this.data.getAno() % 100);
    }

    public String getHora() {
        return String.format("%02d:%02d:%02d",
                this.hora.getHor(),
                this.hora.getMin(),
                this.hora.getSeg());
    }

    public String getNomePaciente() {
        return this.nomePaciente;
    }

    public String getNomeMedico() {
        return this.nomeMedico;
    }
}