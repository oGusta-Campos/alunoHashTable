public class Aluno {

    private String nome;
    private String curso;
    private int idade;

    public Aluno(String nome, String curso, int idade) {
        this.nome = nome;
        this.curso = curso;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return "Aluno{nome='" + nome + "', curso='" + curso + "', idade=" + idade + "}";
    }
}
