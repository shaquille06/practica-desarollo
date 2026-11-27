package excepcion2;
import java.io.*;
public class Main {
    public static void main(String[] args) {
        InputStreamReader isr= new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        String cadena;
        int n = 0;
        int i=1;
        System.out.print("Deme un nùmero entero entre 1 y 20:");
        try
        {
            cadena = br.readLine();
            n=Integer.parseInt(cadena);
        }
       catch(Exception e)
        {
            System.out.println("No tecleó un número entero:"+e);
        }
       while (i<=n)
        {
            System.out.println("2^"+i+" = "+Math.pow(2,i));
            i++;
        }
        System.out.println("El valor de n:"+n);
    }// main
}// clase
