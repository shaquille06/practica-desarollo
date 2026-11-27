package excepcion1;

public class Main {
    public static void main(String[] args) {
        int a;
        try
        {
            a = args.length;
            System.out.println ("a = " + a);
            int b = 42/a;
        }
        catch (ArithmeticException e)
        {
            System.out.println ("Division por cero:\n" + e);
        }
        System.out.println("Fuera del bloque try/catch.");
    }
}
