package problema3;
import java.io.*;
public class ProgramaPrincipal {
    public static void main(String[] args) throws IOException {
        int resulc, resulcub;
        InputStreamReader reader = new InputStreamReader(System.in);
        BufferedReader input = new BufferedReader(reader);
        System.out.print("Introducir el valor numerico:");
        String cadena1 = input.readLine();
        Integer x1 = new Integer(cadena1);
        int valor1 = x1.intValue();
        ElevarPotencia obj1 = new ElevarPotencia();
        obj1.asignarValores(valor1);
        resulc = obj1.calcularCuadrado();
        resulcub = obj1.calcularCubo();
        System.out.println("El cuadrado es:" + resulc);
        System.out.println("El cubo es:" + resulcub);
    }
}
