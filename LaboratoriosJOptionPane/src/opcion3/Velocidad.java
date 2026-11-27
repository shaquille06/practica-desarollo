package opcion3;

public class Velocidad {
   private long tiempo;
   void asignarValores(long t)
        {  tiempo = t; }

    long calcularDistancia()
        {
            long distancia;
            distancia =tiempo * 30000;
            return distancia;
        }
}
