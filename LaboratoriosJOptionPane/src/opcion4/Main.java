package opcion4;
import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        double cantidad;
        double interes;
        int tiempo;
        double cuota,resp;
        double interesMensual;
        String entrada;
        Interes obj= new Interes();
        //Entrada de Datos
        entrada= JOptionPane.showInputDialog(null,"Importe de la Hipoteca");
        cantidad= Double.parseDouble(entrada);
        entrada = JOptionPane.showInputDialog(null,"Tipo de interes (%)");
        interes= Double.parseDouble(entrada);
        entrada=JOptionPane.showInputDialog(null,"Período de amortizaciones(años)");
        tiempo=Integer.parseInt(entrada);
        obj.asignarValores(cantidad,interes,tiempo);
       JOptionPane.showMessageDialog(null,"Cuota Mensual="+obj.procesarCuota(),"RESULTADOS",JOptionPane.INFORMATION_MESSAGE);

    }

}
