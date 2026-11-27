package opcion3;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String input;
        long time;
        Velocidad obj = new Velocidad();
        input = JOptionPane.showInputDialog(null, "Ingrese el Tiempo", "Mi programa en Java", JOptionPane.QUESTION_MESSAGE);
        time =Long.parseLong(input);
        obj.asignarValores(time);
        JOptionPane.showMessageDialog(null,"Distancia Recorrida \n" + "\t"+ obj.calcularDistancia(),"RESULTADO",JOptionPane.INFORMATION_MESSAGE);
    }
}
