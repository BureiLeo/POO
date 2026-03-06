public class Main03{
    public static void main(String[] args) {
        Animal03 pet = new Animal03();

        pet.setNome(""); 

        pet.setNome("Bob");
        pet.setEspecie("Cachorro");

        String resultado = pet.consultarDados();
        System.out.println(resultado);
        
        pet.setNome("Marley");
        System.out.println("Após a alteração: " + pet.consultarDados());
    }
}