package sobrecargaObjetos;

public class Main {
    public static void main(String[] args) {
        Triangulo ob1 = new Triangulo();
        Triangulo ob2 = new Triangulo();
        Triangulo ob3 = new Triangulo();

        ob1.asignarValores(10,2,5);
        ob2.asignarValores(10,2,5);
        ob3.asignarValores(4,5,5);

        System.out.println("El perimetro del primer triangulo es: "+ob1.calcularPerimetro());
        System.out.println("El perimetro del segundo triangulo es: "+ob2.calcularPerimetro());
        System.out.println("El perimetro del tercero triangulo es: "+ob3.calcularPerimetro());

        System.out.println("El triangulo 1 tiene los lados iguales al "+"triangulo 2? "+ob1.determinarLados(ob2));
        System.out.println("El triangulo 2 tiene los lados iguales al "+"triangulo 3? "+ob2.determinarLados(ob3));
        System.out.println("El triangulo 1 tiene los lados iguales al "+"triangulo 3? "+ob1.determinarLados(ob3));

    }
}
