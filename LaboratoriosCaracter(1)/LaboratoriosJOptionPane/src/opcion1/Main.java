package opcion1;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String args[])
     {
         //Titulo e icono por defecto
         JOptionPane.showMessageDialog(null,"Texto del mensaje");
         //Titulo personalizado, icono de aviso
         JOptionPane.showMessageDialog(null,"Texto del mensaje","Titulo del marco",JOptionPane.WARNING_MESSAGE);
         //Titulo personalizado, icono DE ERROR
         JOptionPane.showMessageDialog(null,"Texto del mensaje","Titulo del marco",JOptionPane.ERROR_MESSAGE);
         //Titulo personalizado, sin icono
         JOptionPane.showMessageDialog(null,"Texto del mensaje","Titulo del marco",JOptionPane.PLAIN_MESSAGE);
         //Cómo pedir la introducción de texto (showInputDialog):pedir la introduccion de texto
         String s=JOptionPane.showInputDialog(null,"Escribe tu nombre:","Input",JOptionPane.PLAIN_MESSAGE);
         //SI EL USUARIO HA ESCRITO un valor
         if((s!=null)&&(s.length()>0))
              JOptionPane.showMessageDialog(null,"Hola,\n"+s+".","Bienvenido",JOptionPane.INFORMATION_MESSAGE);
         else
              JOptionPane.showMessageDialog(null,"Es obligatorio escribir tu nombre","Error",JOptionPane.ERROR_MESSAGE);
    }
}
