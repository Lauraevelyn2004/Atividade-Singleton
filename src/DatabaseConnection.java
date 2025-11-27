public class DatabaseConnection {
    // Instância estática privada - única instância da classe
    private static DatabaseConnection instance;

    // Atributo de exemplo - string de conexão com o banco
    private String connectionString;

    /**
     * Construtor privado - impede instanciação direta.
     * Apenas o método getInstance() pode criar instâncias.
     */
    private DatabaseConnection() {
        this.connectionString = "jdbc:mysql://localhost:3306/mydb";
        System.out.println("Conexão com banco de dados criada!");
    }

    /**
     * Método público estático para obter a instância única.
     * Implementa Lazy Initialization: a instância só é criada quando necessária.
     * Sincronizado para garantir thread-safety.
     * 
     * @return A única instância de DatabaseConnection
     */
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    // Getters e Setters
    public String getConnectionString() {
        return connectionString;
    }

    public void setConnectionString(String connectionString) {
        this.connectionString = connectionString;
    }
}