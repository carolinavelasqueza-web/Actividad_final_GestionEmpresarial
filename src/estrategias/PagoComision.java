package estrategias;

public class PagoComision implements EstrategiaPago {
    @Override
    public double calcularPago(double sueldoHora) {
        // 1. Calculamos el valor de la hora con el 20% de comisión
        double valorConComision = sueldoHora * 1.20;
        // 2. Lo multiplicamos por las 160 horas mensuales
        return valorConComision * 160;
    }
}