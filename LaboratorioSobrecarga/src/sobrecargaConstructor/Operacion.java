package sobrecargaConstructor;

public class Operacion {
   private int a,b;
    Operacion (int a1, int b1)		//CONSTRUCTOR SIN PARAMETROS
    { a=a1;
      b=b1; }

   int calcularSuma(int x,int y )       	//METODO DE SUMA RECIBE DOS ENTEROS COMO PARAMETROS
    { int s;
      s=x+y;
      return s;}

   float calcularSuma(float x,float y )
   {
    float s;
    s=x+y;
    return s;}

 int calcularResta() 			//METODO RESTA UTILIZA LOS VALORES DEL CONSTRUCTOR
  { int r;
     r=a-b;
     return r; }

  int calcularResiduo()			//METODO RESIDUO UTILIZA LOS VALORES DEL CONSTRUCTOR
   {   int r;
       r=a%b;
       return r; }

}
