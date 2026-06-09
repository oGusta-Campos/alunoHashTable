public class AlunoHashTable {

    private Node[] table;
    private int tableSize;
    private int count;
    private double loadFactor;

    public AlunoHashTable() {
        this.tableSize = 16;
        this.loadFactor = 0.75;
        this.count = 0;
        this.table = new Node[tableSize];
    }

    private String buildKey(String nome, String curso, int idade) {
        return nome + curso + idade;
    }

    private int hashFunction(String key, int size) {
        long hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = hash + key.charAt(i);
        }
        return (int) (Math.abs(hash) % size);
    }

    private void resize() {
        int newSize = tableSize * 2;
        Node[] newTable = new Node[newSize];

        for (int i = 0; i < tableSize; i++) {
            Node current = table[i];
            while (current != null) {
                int newIndex = hashFunction(current.key, newSize);
                Node next = current.next;
                current.next = newTable[newIndex];
                newTable[newIndex] = current;
                current = next;
            }
        }

        table = newTable;
        tableSize = newSize;
    }

    public void put(String nome, String curso, int idade, Aluno aluno) {
        String key = buildKey(nome, curso, idade);
        int index = hashFunction(key, tableSize);

        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = aluno;
                return;
            }
            current = current.next;
        }

        Node newNode = new Node(key, aluno);
        newNode.next = table[index];
        table[index] = newNode;
        count++;

        if ((double) count / tableSize > loadFactor) {
            resize();
        }
    }

    public Aluno get(String nome, String curso, int idade) {
        String key = buildKey(nome, curso, idade);
        int index = hashFunction(key, tableSize);

        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    public void remove(String nome, String curso, int idade) {
        String key = buildKey(nome, curso, idade);
        int index = hashFunction(key, tableSize);

        Node current = table[index];
        Node previous = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                count--;
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    public boolean containsKey(String nome, String curso, int idade) {
        return get(nome, curso, idade) != null;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void clear() {
        table = new Node[tableSize];
        count = 0;
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        AlunoHashTable ht = new AlunoHashTable();
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Inserir aluno");
            System.out.println("2 - Buscar aluno");
            System.out.println("3 - Remover aluno");
            System.out.println("4 - Verificar se aluno existe");
            System.out.println("5 - Tamanho da tabela");
            System.out.println("6 - Tabela está vazia?");
            System.out.println("7 - Limpar tabela");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Curso: ");
                String curso = scanner.nextLine();
                System.out.print("Idade: ");
                int idade = scanner.nextInt();
                scanner.nextLine();
                Aluno aluno = new Aluno(nome, curso, idade);
                ht.put(nome, curso, idade, aluno);
                System.out.println("Aluno inserido com sucesso.");

            } else if (opcao == 2) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Curso: ");
                String curso = scanner.nextLine();
                System.out.print("Idade: ");
                int idade = scanner.nextInt();
                scanner.nextLine();
                Aluno encontrado = ht.get(nome, curso, idade);
                if (encontrado != null) {
                    System.out.println("Aluno encontrado: " + encontrado);
                } else {
                    System.out.println("Aluno não encontrado.");
                }

            } else if (opcao == 3) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Curso: ");
                String curso = scanner.nextLine();
                System.out.print("Idade: ");
                int idade = scanner.nextInt();
                scanner.nextLine();
                ht.remove(nome, curso, idade);
                System.out.println("Aluno removido (se existia).");

            } else if (opcao == 4) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Curso: ");
                String curso = scanner.nextLine();
                System.out.print("Idade: ");
                int idade = scanner.nextInt();
                scanner.nextLine();
                boolean existe = ht.containsKey(nome, curso, idade);
                System.out.println("Aluno existe? " + existe);

            } else if (opcao == 5) {
                System.out.println("Total de alunos: " + ht.size());

            } else if (opcao == 6) {
                System.out.println("Tabela vazia? " + ht.isEmpty());

            } else if (opcao == 7) {
                ht.clear();
                System.out.println("Tabela limpa com sucesso.");

            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        System.out.println("Encerrando...");
        scanner.close();
    }
}