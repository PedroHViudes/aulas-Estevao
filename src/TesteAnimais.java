public class TesteAnimais {
    public static void main(String[] args) {
        Cachorro meuCachorro = new Cachorro();
        Gato meuGato = new Gato();

        System.out.println("Testando Cachorro:");
        meuCachorro.emitirSom();
        meuCachorro.mover();

        System.out.println("\nTestando Gato:");
        meuGato.emitirSom();
        meuGato.mover();
    }
}
