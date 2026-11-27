package caracter;

public class Calificacion {
    private int nota;
    //Métodos
    public void asignarValores(int n)
    { nota =n; }
    public String  calcularCalificacion() {
        String notaletra=" ";
        if ((nota < 3) && (nota >= 0))
            notaletra = "Muy deficiente";
        else if ((nota < 5) && (nota >= 3))
            notaletra = "Insuficiente";
        else if ((nota < 6) && (nota >= 5))
            notaletra = "Suficiente";
        else if ((nota < 7) && (nota >= 6))
            notaletra = "Bien";
        else if ((nota < 9) && (nota >= 7))
            notaletra = "Notable";
        else if ((nota <= 10) && (nota >= 9))
            notaletra = "Sobresaliente";
        return notaletra;
    }
}
