package caracter;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        //Declaración Variables
        char resp = 's';
        int nota;
        String texto2;
        Calificacion objeto = new Calificacion();
        //Instrucciones
        BufferedReader input =new BufferedReader(new InputStreamReader(System.in));
        while ((resp == 's') || (resp == 'S')) {
            System.out.print("Introducir la Calificacion:");
            texto2 = input.readLine();
            nota = Integer.parseInt(texto2);
            while ((nota < 0)||(nota >10))
            {
                System.out.print("El valor es incorrecto, introducir el valor correspondiente 1-10:");
                texto2 = input.readLine();
                nota = Integer.parseInt(texto2);
            }
            objeto.asignarValores(nota);
            //Salida
            System.out.print("La calificación es:" + objeto.calcularCalificacion() + "\n");
            System.out.println("Pulse s/S para continuar, cualquier otro caracter para salir: ");
            String caracter = input.readLine();
            resp = caracter.charAt(0);
        }
    }
}
