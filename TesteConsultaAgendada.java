import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TesteConsultaAgendada {

    // Fernanda Cristina Oliveira Pinheiro - Letícia Amaral Xavier
    // Exercício 3: Para testar a classe criada siga os passos abaixo respeitando a ordem em que eles serão solicitados:
    // • Usando a classe ConsultaAgendada instancie o objeto p1 inicializado-o com o construtor ConsultaAgendada (int h, int mi, int s, int d, int m, int a, String p, String m);
    // • Exiba todas as propriedades de p1;
    // • Agora instancie o objeto p2 usando o construtor ConsultaAgendada ();
    // • Exiba todas as propriedades de p2;
    // • Usando os métodos setData(), setHora(), setNomePaciente(), setNomeMedico altere as propriedades de p1;
    // • Exiba todas as propriedades de p1 novamente.
    // • Exiba a quantidade final de consultas.

    public static void main(String[] args) {

        String nomeArquivo = "CBTLPR1_PROVA2_EX4.txt";

        try {
            PrintWriter arquivo = new PrintWriter(new FileWriter(nomeArquivo));

            imprimir(arquivo, "// Fernanda Cristina Oliveira Pinheiro - Letícia Amaral Xavier");
            imprimir(arquivo, "// Exercício 4: Escreva todo o resultado obtido no exercício 3 em um arquivo texto.");
            imprimir(arquivo, "");

            // 1. Instanciando p1 com o construtor com parâmetros
            ConsultaAgendada p1 = new ConsultaAgendada(
                    14, 30, 0,              // hora, minuto, segundo
                    25, 6, 2026,            // dia, mês, ano
                    "Maria Silva",          // nome do paciente
                    "Dr. João Pereira"      // nome do médico
            );

            // 2. Exibindo todas as propriedades de p1
            imprimir(arquivo, "===== DADOS DA CONSULTA P1 =====");
            imprimir(arquivo, "Data: " + p1.getData());
            imprimir(arquivo, "Hora: " + p1.getHora());
            imprimir(arquivo, "Paciente: " + p1.getNomePaciente());
            imprimir(arquivo, "Médico: " + p1.getNomeMedico());

            // 3. Instanciando p2 com o construtor vazio
            imprimir(arquivo, "");
            imprimir(arquivo, "===== CADASTRO DA CONSULTA P2 =====");

            ConsultaAgendada p2 = new ConsultaAgendada();

            // 4. Exibindo todas as propriedades de p2
            imprimir(arquivo, "");
            imprimir(arquivo, "===== DADOS DA CONSULTA P2 =====");
            imprimir(arquivo, "Data: " + p2.getData());
            imprimir(arquivo, "Hora: " + p2.getHora());
            imprimir(arquivo, "Paciente: " + p2.getNomePaciente());
            imprimir(arquivo, "Médico: " + p2.getNomeMedico());

            // 5. Alterando as propriedades de p1 usando os métodos set sem parâmetros
            imprimir(arquivo, "");
            imprimir(arquivo, "===== ALTERANDO OS DADOS DA CONSULTA P1 =====");

            p1.setData();
            p1.setHora();
            p1.setNomePaciente();
            p1.setNomeMedico();

            // 6. Exibindo todas as propriedades de p1 novamente
            imprimir(arquivo, "");
            imprimir(arquivo, "===== DADOS ATUALIZADOS DA CONSULTA P1 =====");
            imprimir(arquivo, "Data: " + p1.getData());
            imprimir(arquivo, "Hora: " + p1.getHora());
            imprimir(arquivo, "Paciente: " + p1.getNomePaciente());
            imprimir(arquivo, "Médico: " + p1.getNomeMedico());

            // 7. Exibindo a quantidade final de consultas
            imprimir(arquivo, "");
            imprimir(arquivo, "===== QUANTIDADE FINAL DE CONSULTAS =====");
            imprimir(arquivo, "Quantidade de consultas: " + p1.getAmostra());

            arquivo.close();

            System.out.println();
            System.out.println("Arquivo " + nomeArquivo + " criado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao criar o arquivo texto.");
        }
    }

    public static void imprimir(PrintWriter arquivo, String texto) {
        System.out.println(texto);
        arquivo.println(texto);
    }
}