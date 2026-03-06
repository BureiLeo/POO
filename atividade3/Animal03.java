
public class Animal03{
    private String nome;
    private String especie;

    public String consultarDados() {
        return "Nome: " + nome + ", Espécie: " + especie;
    }

    public void setNome(String novoNome) {
        if (novoNome != null && !novoNome.isBlank()) {
            this.nome = novoNome;
        } else {
            System.out.println("Erro: Nome vazio não é permitido.");
        }
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }
}