package opcion2;
import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        /* Declaración de variables*/
        float k,c, r;
        int g;
        String input;
        /* Declaración y creación del objeto*/
        Temperatura objeto = new Temperatura( );
        // Instrucciones
        input = JOptionPane.showInputDialog(null, "Ingrese la Temperatura", "Practica", JOptionPane.QUESTION_MESSAGE);
        g =Integer.parseInt(input);
        objeto.asignarValores (g);
        c= objeto.calcularCelsius();
        r = objeto.calcularRankie();
        k= objeto.calcularKelvin(c);
        JOptionPane.showMessageDialog(null,"Temperatura en Celsius=>"+ c+"\nTemperatura en Kelvin=>" + k+ "\nTemperatura en Rankin=>"+r,"RESULTADOS",JOptionPane.INFORMATION_MESSAGE);
    }
}
