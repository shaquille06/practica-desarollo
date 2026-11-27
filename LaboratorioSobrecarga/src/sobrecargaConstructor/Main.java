package sobrecargaConstructor;

public class Main {
    public static void main(String[] args) {
        Operacion obj = new Operacion(20,10);
        int x,z;
        float y;
        System.out.println("Suma Resta Residuo"+"\n");
        x=obj.calcularSuma(50,20);
        System.out.println("Suma: "+x+"\n");
        y=obj.calcularSuma(10.5f,3.2f);
        System.out.println("Suma: "+y+"\n");
        x=obj.calcularResta();
        System.out.println("Resta: "+x+"\n");
        z=obj.calcularResiduo();
        System.out.println("Residuo: "+z+"\n");
    }
}
