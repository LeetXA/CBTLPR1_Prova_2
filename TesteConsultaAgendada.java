public class TesteConsultaAgendada {

// Fernanda Cristina Oliveira Pinheiro - Letícia Amaral Xavier
// Exercício 3: Para testar a classe criada siga os passos abaixo respeitando a ordem em que eles  serão solicitados: 
//• Usando a classe ConsultaAgendada instancie o objeto p1 inicializado-o com o construtor ConsultaAgendada (int h, int mi, int s, int d, int m, int a, String p, String m); 
//• Exiba todas as propriedades de p1; 
//• Agora instancie o objeto p2 usando o construtor ConsultaAgendada (); 
//• Exiba todas as propriedades de p2; 
//• Usando os métodos setData(), setHora(), setNomePaciente(), setNomeMedico altere as propriedades de p1; 
//• Exiba todas as propriedades de p1 novamente. 
//• Exiba a quantidade final de consultas. 

    public static void main(String[] args) {

        // 1. Instanciando p1 com o construtor com parâmetros
        ConsultaAgendada p1 = new ConsultaAgendada(
                14, 30, 0,              // hora, minuto, segundo
                25, 6, 2026,            // dia, mês, ano
                "Maria Silva",          // nome do paciente
                "Dr. João Pereira"      // nome do médico
        );

        // 2. Exibindo todas as propriedades de p1
        System.out.println("===== DADOS DA CONSULTA P1 =====");
        System.out.println("Data: " + p1.getData());
        System.out.println("Hora: " + p1.getHora());
        System.out.println("Paciente: " + p1.getNomePaciente());
        System.out.println("Médico: " + p1.getNomeMedico());

        // 3. Instanciando p2 com o construtor vazio
        System.out.println("\n===== CADASTRO DA CONSULTA P2 =====");
        ConsultaAgendada p2 = new ConsultaAgendada();

        // 4. Exibindo todas as propriedades de p2
        System.out.println("\n===== DADOS DA CONSULTA P2 =====");
        System.out.println("Data: " + p2.getData());
        System.out.println("Hora: " + p2.getHora());
        System.out.println("Paciente: " + p2.getNomePaciente());
        System.out.println("Médico: " + p2.getNomeMedico());

        // 5. Alterando as propriedades de p1 usando os métodos set sem parâmetros
        System.out.println("\n===== ALTERANDO OS DADOS DA CONSULTA P1 =====");
        p1.setData();
        p1.setHora();
        p1.setNomePaciente();
        p1.setNomeMedico();

        // 6. Exibindo todas as propriedades de p1 novamente
        System.out.println("\n===== DADOS ATUALIZADOS DA CONSULTA P1 =====");
        System.out.println("Data: " + p1.getData());
        System.out.println("Hora: " + p1.getHora());
        System.out.println("Paciente: " + p1.getNomePaciente());
        System.out.println("Médico: " + p1.getNomeMedico());

        // 7. Exibindo a quantidade final de consultas
        System.out.println("\n===== QUANTIDADE FINAL DE CONSULTAS =====");
        System.out.println("Quantidade de consultas: " + p1.getAmostra());
    }
}