package problema1;

public class Hipotenusa {
    private float a;
    private float b;

    public void asignarValores(float a1, float b1) {
        a=a1;
        b=b1;
    }

    public double calcularHipotenusa()
    {
        double resultado;
        resultado = Math.sqrt(Math.pow(a,2)+Math.pow(b,2));
        return (resultado);
    }

}
