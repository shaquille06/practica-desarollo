package opcion4;
//Diseñe un programa que calcule cuánto es costo total de la hipoteca a pagar por mes.
// Los datos de entrada son importe de la hipoteca, interés y  años de amortización.

public class Interes {
    private double importe;
    private double inte;
    private int tiempo;

    void asignarValores(double cant,double interes,int tiemp)
    {
        importe=cant;
        inte=interes;
        tiempo=tiemp; 	}
    double procesarCuota()
    {
        double interesMensual=inte/(12*100);
        double cuota=(importe*interesMensual)/(1.0-1.0/Math.pow(1+interesMensual,tiempo*12));
        return Math.round(cuota*100)/100.00;
    }

}
