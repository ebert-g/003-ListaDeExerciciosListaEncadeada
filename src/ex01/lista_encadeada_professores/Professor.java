package ex01.lista_encadeada_professores;

public class Professor {
    private String nome;

    public Professor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Professores{");
        sb.append("nome=").append(nome);
        sb.append('}');
        return sb.toString();
    }

}
