import java.util.Scanner;
import java.util.InputMismatchException;

// Letícia Amaral Xavier CB303920X - Fernanda Cristina Oliveira Pinheiro CB3038751
// CBTLPR1_TP03

public class Hora {

    // =========================
    // ATRIBUTOS

    private int hora;
    private int min;
    private int seg;

    private final Scanner entrada = new Scanner(System.in);

    // =========================
    // CONSTRUTORES

    // Construtor vazio
    public Hora() {
        this.setHor();
        this.setMin();
        this.setSeg();
    }

    // Construtor com parâmetros
    public Hora(int h, int m, int s) {
        this.setHor(h);
        this.setMin(m);
        this.setSeg(s);
    }

    // =========================
    // SETTERS COM PARÂMETROS

    public void setHor(int h) {
        if (h < 0 || h > 23) {
            throw new IllegalArgumentException("Hora inválida.");
        }

        this.hora = h;
    }

    public void setMin(int m) {
        if (m < 0 || m > 59) {
            throw new IllegalArgumentException("Minuto inválido.");
        }

        this.min = m;
    }

    public void setSeg(int s) {
        if (s < 0 || s > 59) {
            throw new IllegalArgumentException("Segundo inválido.");
        }

        this.seg = s;
    }

    // =========================
    // SETTERS SEM PARÂMETROS
    // Permitem digitar os valores

    public void setHor() {
        boolean valido = false;

        do {
            try {
                System.out.print("Digite a hora (0-23): ");
                int h = entrada.nextInt();

                this.setHor(h);
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                entrada.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (!valido);
    }

    public void setMin() {
        boolean valido = false;

        do {
            try {
                System.out.print("Digite os minutos (0-59): ");
                int m = entrada.nextInt();

                this.setMin(m);
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                entrada.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (!valido);
    }

    public void setSeg() {
        boolean valido = false;

        do {
            try {
                System.out.print("Digite os segundos (0-59): ");
                int s = entrada.nextInt();

                this.setSeg(s);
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
    // GETTERS

    public int getHor() {
        return this.hora;
    }

    public int getMin() {
        return this.min;
    }

    public int getSeg() {
        return this.seg;
    }

    // =========================
    // MÉTODOS DE EXIBIÇÃO

    // Retorna no formato hh:mm:ss
    public String getHora1() {
        return String.format("%02d:%02d:%02d",
                this.hora,
                this.min,
                this.seg);
    }

    // Retorna no formato hh:mm:ss AM/PM
    public String getHora2() {
        String periodo;
        int horaFormatada = this.hora;

        if (this.hora >= 12) {
            periodo = "PM";
        } else {
            periodo = "AM";
        }

        if (horaFormatada == 0) {
            horaFormatada = 12;
        } else if (horaFormatada > 12) {
            horaFormatada -= 12;
        }

        return String.format("%02d:%02d:%02d (%s)",
                horaFormatada,
                this.min,
                this.seg,
                periodo);
    }

    // Retorna o total de segundos
    public int getSegundos() {
        return this.hora * 3600 + this.min * 60 + this.seg;
    }
}