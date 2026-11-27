package opcion2;

public class Temperatura {
    /*Declaración atributos de la clase*/
    private int grado;
    /* Implementación de métodos*/
    public void asignarValores(int g)
    {  grado = g; }

    public float calcularKelvin(float cel)
    {
        float kelvin;
        kelvin = cel + 273;
        return (kelvin);
    }

    public float calcularRankie()
    {
        float rankin;
        rankin =  grado + 460;
        return (rankin);
    }

    public float calcularCelsius()
    {
        float celsius;
        celsius  =  (grado - 32)  * (5/9.0f);
        return (celsius);  }
}
