package sobrecargaMetodos;

public class SobrecargaMetodos {
    private int valor;
    SobrecargaMetodos(int num)
    {
        valor=num;
    }
    public void calcularPrueba()
    {
        System.out.println("Método sin argumentos");
    }
    //Sobrecarga de calcularPrueba() con un parámetro tipo int
    public void calcularPrueba( int x)
    {
        System.out.println("Método con 1 argumento");
        System.out.println("X="+x);

    }
    //Sobrecarga de calcularPrueba() con dos parámetros tipo int
    public void calcularPrueba( int x, int y)
    {
        System.out.println("Método con 2 argumentos.");
        System.out.println("X="+x+"; y="+y);
    }
    //Sobrecarga de calcularPrueba() con tres parámetros
    public void calcularPrueba( double x, double y, double z)
    {
        System.out.println("Método con 3 argumentos.");
        System.out.println("X="+x+"; y="+y+"; z="+z);
    }

}
