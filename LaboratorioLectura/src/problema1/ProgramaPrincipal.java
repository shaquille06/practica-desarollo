package problema1;

import java.io.*;

public class ProgramaPrincipal {
    public static void main(String[] args)throws IOException
    {
        InputStreamReader reader = new InputStreamReader(System.in);
        BufferedReader input = new BufferedReader(reader);
        System.out.print("Introducir el valor N1:");
        String cadena1 = input.readLine();
        Float x1 = new Float(cadena1);
        float valor1 = x1.floatValue();
        System.out.print("Introducir el valor N2:");
        String cadena2 = input.readLine();
        Float x2 = new Float(cadena2);
        float valor2 = x2.floatValue();
        Hipotenusa obj1 = new Hipotenusa();
        obj1.asignarValores(valor1,valor2);
        double resul= obj1.calcularHipotenusa();
        System.out.println("El resultado de la Hipotenusa="+ resul);

    }
}
