package problema2;

public class Temperatura {
    private int grado;
    public void asignarValores(int grado1)
    {
        grado=grado1;
    }
    public float calcularKelvin(float c)
    {   float kelvin;
        kelvin = c + 273;
        return kelvin;
    }
    public float calcularRankine()
    {   float rankine;
        rankine =  grado + 460;
        return (rankine);
    }
    public float calcularCelsius()
    {  float celsius;
        celsius = (grado - 32)* (5/9.0f);
       return celsius;
    }
}
