package problema2;
import java.io.*;

public class ProgramaPrincipal {
    public static void main(String[] args) throws IOException
    {   float resulc,resulk,resulr;
        InputStreamReader reader = new InputStreamReader(System.in);
        BufferedReader input = new BufferedReader(reader);
        System.out.print("Introducir el valor grado:");
        String cadena1 = input.readLine();
        Integer x1 = new Integer(cadena1);
        int valor1 = x1.intValue();
        Temperatura obj1 = new Temperatura();
        obj1.asignarValores(valor1);
        resulc= obj1.calcularCelsius();
        resulr= obj1.calcularRankine();
        resulk=obj1.calcularKelvin(resulc);
        System.out.println("El resultado de Celsius="+ resulc);
        System.out.println("El resultado de Rankine="+ resulr);
        System.out.println("El resultado de Kelvin="+ resulk);

    }
}
