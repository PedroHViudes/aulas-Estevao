public class TesteFiguras {
    public static void main(String[] args) {
        Quadrado meuQuadrado = new Quadrado(5.0);
        Circulo meuCirculo = new Circulo(3.0);

        System.out.println("\nTestando Quadrado:");
        System.out.println("Área do Quadrado: " + meuQuadrado.calcularArea());
        System.out.println("Perímetro do Quadrado: " + meuQuadrado.calcularPerimetro());

        System.out.println("\nTestando Círculo:");
        System.out.println("Área do Círculo: " + meuCirculo.calcularArea());
        System.out.println("Perímetro do Círculo: " + meuCirculo.calcularPerimetro());
    }
}
