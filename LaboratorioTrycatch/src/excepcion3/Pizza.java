package excepcion3;

public class Pizza {
    private double precio,r;

    void asignarValores(float prec,double radio)
    {
        precio=prec;
        r=radio;
    }

    double calcularLongitud()
    {
        double lon;
        lon=2*3.1416*r;
        return lon;
    }

    double calcularArea()
    {
        double area,p;
        area=3.1416*(r*r);
        p=calcularPrecio(area);
        return p;
    }
    double calcularVolumen()
    {
        double vol;
        vol=((4.0/3.0)*3.1416*(r*r*r))/2;
        return vol;
    }
    double calcularPrecio(double a)
    {
        precio=precio/a;
        return precio;
    }
}
