package estrategias;

public class PagoPorHora implements EstrategiaPago {
    @Override
    public double calcularPago(double sueldoHora) {
        // Cálculo basado en 160 horas mensuales
        return sueldoHora * 160;
    }
}