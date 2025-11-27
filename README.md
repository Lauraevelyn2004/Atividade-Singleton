## Padrão de Projeto Singleton ##

Autora: Laura Oliveira  
Disciplina: Linguagens e Técnicas de Programação III  
Instituto Federal de Educação, Ciência e Tecnologia do Sul de Minas Gerais – Campus Machado

---

## Introdução ##

O padrão de projeto Singleton garante que apenas uma única instância de uma classe exista durante toda a execução do sistema.  
Ele é usado quando é necessário controle centralizado, consistência global e economia de recursos.

---

## Problema que o Padrão Resolve ##

Alguns componentes do sistema não podem ter múltiplas instâncias sem gerar problemas, como:  
- inconsistência de dados  
- conflitos de acesso  
- desperdício de memória  
- perda de sincronização  

Esse problema ocorre em sistemas de configuração, logs, conexões com banco de dados, caches e controladores de hardware.

---

## Solução Proposta pelo Singleton ##

O Singleton resolve esse problema garantindo:
- Construtor privado  
- Atributo estático que armazena a instância  
- Método público de acesso controlado  

Opcionalmente, inclui thread-safety.

---

## Diagrama UML ##
```
┌────────────────────────────────────────────┐  
│               <<singleton>>                │  
│             DatabaseConnection              │  
├────────────────────────────────────────────┤  
│ - instance: DatabaseConnection    (static) │  
│ - connectionString: String                 │  
├────────────────────────────────────────────┤  
│ - DatabaseConnection()                     │  
│ + getInstance(): DatabaseConnection (static)│  
│ + getConnectionString(): String            │  
│ + setConnectionString(String): void        │  
└────────────────────────────────────────────┘  
```
---

## Implementação em Java ##

### DatabaseConnection.java ###
public class DatabaseConnection {

    private static DatabaseConnection instance;
    private String connectionString;

    private DatabaseConnection() {
        this.connectionString = "jdbc:mysql://localhost:3306/mydb";
        System.out.println("Conexão com banco de dados criada!");
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public String getConnectionString() {
        return connectionString;
    }

    public void setConnectionString(String connectionString) {
        this.connectionString = connectionString;
    }
}

### Main.java ###
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTANDO PADRÃO SINGLETON ===\n");

        DatabaseConnection conn1 = DatabaseConnection.getInstance();
        DatabaseConnection conn2 = DatabaseConnection.getInstance();
        DatabaseConnection conn3 = DatabaseConnection.getInstance();

        System.out.println("\nInformações das Conexões:");
        System.out.println("Conexão 1: " + conn1.getConnectionString());
        System.out.println("Conexão 2: " + conn2.getConnectionString());
        System.out.println("Conexão 3: " + conn3.getConnectionString());

        System.out.println("\nHashCode das Referências:");
        System.out.println("HashCode de conn1: " + conn1.hashCode());
        System.out.println("HashCode de conn2: " + conn2.hashCode());
        System.out.println("HashCode de conn3: " + conn3.hashCode());

        System.out.println("\nComparação de Referências:");
        if (conn1 == conn2 && conn2 == conn3) {
            System.out.println("✓ SUCESSO: Todas as referências apontam para a MESMA instância!");
        } else {
            System.out.println("✗ ERRO: As referências são diferentes!");
        }

        System.out.println("\n=== TESTE DE COMPARTILHAMENTO DE ESTADO ===");
        conn1.setConnectionString("jdbc:mysql://localhost:3306/newdb");

        System.out.println("\nNovos valores:");
        System.out.println("Conexão 1: " + conn1.getConnectionString());
        System.out.println("Conexão 2: " + conn2.getConnectionString());
        System.out.println("Conexão 3: " + conn3.getConnectionString());
    }
}

---

## Como Executar ##

No diretório `src`, compile e execute:

javac *.java  
java Main

---

## Estrutura Recomendada do Projeto ##
```
singleton-pattern/  
│  
├── README.md  
├── src/  
│   ├── DatabaseConnection.java  
│   └── Main.java  
└── diagrams/  
    └── singleton-uml.png  
```
---

## Considerações Finais ##

O Singleton é um padrão simples e eficiente quando usado corretamente.  
Ele garante instância única, economia de recursos e controle centralizado.  
Entretanto, deve ser aplicado com cautela para evitar acoplamento excessivo e dificuldades de teste.
