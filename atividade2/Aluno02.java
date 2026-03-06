public class Aluno02{

    private String nome;
    private double nota;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarNota(double valor) {
        if (valor > 0 && nota + valor <= 10) {
            nota += valor;
            System.out.println("Nota adicionada com sucesso!");
        }
    }

    public void retirarNota(double valor) {
        if (valor > 0 && nota - valor >= 0) {
            nota -= valor;
            System.out.println("Nota retirada com sucesso!");
        }
    }

    public double consultarNota() {
        return nota;
    }
}