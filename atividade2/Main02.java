public class Main02 {
    public static void main(String[] args) {

        Aluno02 aluno1 = new Aluno02(); 
        aluno1.setNome("Carlos");

        aluno1.adicionarNota(7);
        System.out.println("Nota atual: " + aluno1.consultarNota());
 
        aluno1.retirarNota(3);
        System.out.println("Nota atual: " + aluno1.consultarNota());

}
}