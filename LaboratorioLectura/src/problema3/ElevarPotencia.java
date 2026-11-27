package problema3;

public class ElevarPotencia {
    private int numero;
    public void asignarValores(int num)
    {
        numero=num;
    }
    public int calcularCuadrado()
    {
        double  resulcua;
        resulcua= Math.pow(numero,2);
        return (int)resulcua;
    }
    public int calcularCubo()
    {
        double  resulcub;
        resulcub=Math.pow(numero,3);
        return (int)resulcub;
    }
}
