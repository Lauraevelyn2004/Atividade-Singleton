public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTANDO PADRÃO SINGLETON ===\n");

        // Tentando obter múltiplas "instâncias"
        DatabaseConnection conn1 = DatabaseConnection.getInstance();
        DatabaseConnection conn2 = DatabaseConnection.getInstance();
        DatabaseConnection conn3 = DatabaseConnection.getInstance();

        // Exibindo informações das conexões
        System.out.println("\nInformações das Conexões:");
        System.out.println("Conexão 1: " + conn1.getConnectionString());
        System.out.println("Conexão 2: " + conn2.getConnectionString());
        System.out.println("Conexão 3: " + conn3.getConnectionString());

        // Verificando identidade dos objetos através do hashCode
        System.out.println("\nHashCode das Referências:");
        System.out.println("HashCode de conn1: " + conn1.hashCode());
        System.out.println("HashCode de conn2: " + conn2.hashCode());
        System.out.println("HashCode de conn3: " + conn3.hashCode());

        // Comparação direta de referências
        System.out.println("\nComparação de Referências:");
        if (conn1 == conn2 && conn2 == conn3) {
            System.out.println("✓ SUCESSO: Todas as referências apontam para a MESMA instância!");
            System.out.println("  Isso confirma que o padrão Singleton foi implementado corretamente.");
        } else {
            System.out.println("✗ ERRO: As referências apontam para instâncias DIFERENTES!");
        }

        // Teste de compartilhamento de estado
        System.out.println("\n=== TESTE DE COMPARTILHAMENTO DE ESTADO ===");
        System.out.println("\nModificando a conexão através de conn1...");
        conn1.setConnectionString("jdbc:mysql://localhost:3306/newdb");

        System.out.println("\nVerificando se a mudança é refletida em todas as referências:");
        System.out.println("Conexão 1: " + conn1.getConnectionString());
        System.out.println("Conexão 2: " + conn2.getConnectionString());
        System.out.println("Conexão 3: " + conn3.getConnectionString());

        System.out.println("\n✓ Como todas mostram o novo valor, confirmamos que");
        System.out.println("  compartilham a mesma instância e o mesmo estado!");
    }
}