abstract class Animal {
    String nome;
    int idade;

    public void emitirSom() {
        System.out.println("O animal está emitindo um som.");
    }

    public abstract void mover();
}
