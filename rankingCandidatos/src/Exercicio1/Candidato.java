package Exercicio1;

public class Candidato {
    private double nota;
    private int anos;
    private String nome;

    public Candidato(double nota, int anos, String nome) {
        this.nota = nota;
        this.anos = anos;
        this.nome = nome;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public int getAnos() {
        return anos;
    }

    public void setAnos(int anos) {
        this.anos = anos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s | Nota técnica: %.2f | Anos de experiência: %d",nome,nota,anos);
    }
}
