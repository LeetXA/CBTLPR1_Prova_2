import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

// Fernanda Cristina Oliveira Pinheiro - Letícia Amaral Xavier
// Exercício 1: Reescreva as propriedades e métodos da classe Data, deixando-os de acordo com o padrão UML (Getter e Setter).

public class Data {

    // =========================
    // ATRIBUTOS

    private int dia;
    private int mes;
    private int ano;

    private final Scanner entrada = new Scanner(System.in);

    // =========================
    // CONSTRUTORES

    // Construtor vazio
    public Data() {
        this.dia = 1;
        this.mes = 1;
        this.ano = 1;

        this.entraAno();
        this.entraMes();
        this.entraDia();
    }

    // Construtor com parâmetros
    public Data(int dia, int mes, int ano) {
        this.dia = 1;
        this.mes = 1;
        this.ano = 1;

        this.setAno(ano);
        this.setMes(mes);
        this.setDia(dia);
    }

    // =========================
    // GETTERS

    public int getDia() {
        return this.dia;
    }

    public int getMes() {
        return this.mes;
    }

    public int getAno() {
        return this.ano;
    }

    // =========================
    // SETTERS

    public void setDia(int dia) {
        if (!this.validarDia(dia, this.mes, this.ano)) {
            throw new IllegalArgumentException("Dia inválido para o mês e ano informados.");
        }

        this.dia = dia;
    }

    public void setMes(int mes) {
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mês inválido.");
        }

        if (!this.validarDia(this.dia, mes, this.ano)) {
            throw new IllegalArgumentException("O dia atual não existe no mês informado.");
        }

        this.mes = mes;
    }

    public void setAno(int ano) {
        if (ano <= 0) {
            throw new IllegalArgumentException("Ano inválido.");
        }

        if (!this.validarDia(this.dia, this.mes, ano)) {
            throw new IllegalArgumentException("A data atual é inválida para o ano informado.");
        }

        this.ano = ano;
    }

    // =========================
    // MÉTODOS DE ENTRADA

    public void entraDia() {
        boolean valido = false;

        do {
            try {
                System.out.print("Digite o dia: ");
                int diaInformado = entrada.nextInt();

                this.setDia(diaInformado);
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                entrada.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (!valido);
    }

    public void entraMes() {
        boolean valido = false;

        do {
            try {
                System.out.print("Digite o mês: ");
                int mesInformado = entrada.nextInt();

                this.setMes(mesInformado);
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                entrada.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (!valido);
    }

    public void entraAno() {
        boolean valido = false;

        do {
            try {
                System.out.print("Digite o ano: ");
                int anoInformado = entrada.nextInt();

                this.setAno(anoInformado);
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                entrada.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (!valido);
    }

    // =========================
    // MÉTODOS DE EXIBIÇÃO

    public String mostra1() {
        return String.format("%02d/%02d/%04d", this.dia, this.mes, this.ano);
    }

    public String mostra2() {
        String[] meses = {
            "Janeiro",
            "Fevereiro",
            "Março",
            "Abril",
            "Maio",
            "Junho",
            "Julho",
            "Agosto",
            "Setembro",
            "Outubro",
            "Novembro",
            "Dezembro"
        };

        return String.format("%02d/%s/%04d",
                this.dia,
                meses[this.mes - 1],
                this.ano);
    }

    public void apresentaDataAtual() {
        LocalDate dataAtual = LocalDate.now();

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Data atual: " + dataAtual.format(formato));
    }

    // =========================
    // MÉTODOS DE CÁLCULO

    public boolean bissexto() {
        return this.ehBissexto(this.ano);
    }

    public int diasTranscorridos() {
        int[] diasPorMes = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if (this.bissexto()) {
            diasPorMes[1] = 29;
        }

        int total = this.dia;

        for (int i = 0; i < this.mes - 1; i++) {
            total += diasPorMes[i];
        }

        return total;
    }

    // =========================
    // MÉTODOS PRIVADOS DE VALIDAÇÃO

    private boolean validarDia(int dia, int mes, int ano) {
        if (dia < 1) {
            return false;
        }

        if (mes < 1 || mes > 12) {
            return false;
        }

        if (ano <= 0) {
            return false;
        }

        int quantidadeDiasMes;

        switch (mes) {
            case 2:
                quantidadeDiasMes = this.ehBissexto(ano) ? 29 : 28;
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                quantidadeDiasMes = 30;
                break;

            default:
                quantidadeDiasMes = 31;
                break;
        }

        return dia <= quantidadeDiasMes;
    }

    private boolean ehBissexto(int ano) {
        return ano % 400 == 0 || ano % 4 == 0 && ano % 100 != 0;
    }
}