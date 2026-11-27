package sobrecargaMetodos;

public class Main {
    public static void main(String[] args) {
        SobrecargaMetodos objeto = new SobrecargaMetodos(5);
        objeto.calcularPrueba();
        objeto.calcularPrueba(29);
        objeto.calcularPrueba(21,19);
        objeto.calcularPrueba(-2.5,10.0,5.1);

    }
}
