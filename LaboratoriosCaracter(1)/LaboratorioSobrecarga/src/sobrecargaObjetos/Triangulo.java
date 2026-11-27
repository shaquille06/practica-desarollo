package sobrecargaObjetos;

public class Triangulo {
    private int a,b,c;
    void asignarValores(int m,int n,int w)
    {
        a=m;
        b=n;
        c=w;
    }
    boolean determinarLados(Triangulo x)
    {
        boolean res;
        res=((x.a==a)&(x.b==b)&(x.c==c));
        return res;
    }//fin lados
    int calcularPerimetro()
    {
        int p;
        p=(a+b+c)/2;
        return p;
    }//fin perimetro


}
