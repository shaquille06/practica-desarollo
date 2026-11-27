package excepcion3;
import java.text.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException
    {
        double r;
        float diam=0.0f,prec=0.0f;
        int sw=1;
        String cadena;
        InputStreamReader isr=new InputStreamReader(System.in);
        BufferedReader br= new BufferedReader(isr);
        //20, 30.50
        DecimalFormat f= new DecimalFormat("$#,##0.00");
        Pizza obj= new Pizza();
        while (sw==1)
        {
            try
            {
                System.out.print("Introduzca el diametro de la pizza: ");
                cadena=br.readLine();
                diam= Float.parseFloat(cadena);
                System.out.print("Introduzca el precio de la pizza: ");
                cadena=br.readLine();
                prec= Float.parseFloat(cadena);
                sw=0;
            }
            catch(NumberFormatException e)
            {
                System.out.println("Error"+e);
                //sw=1;
            }

        }//cierre del while

        r=diam/2.0;
        System.out.println();
        System.out.println();
        obj.asignarValores(prec,r);
        System.out.println("---------------------------------------------------");
        System.out.println("La longitud de la pizza es de: "+" "+f.format(obj.calcularLongitud()));
        System.out.println("El area de la pizza es de: "+" "+f.format(obj.calcularArea()));
        System.out.println("El volumen de la pizza es de: "+" "+f.format(obj.calcularVolumen()));
    }
}
