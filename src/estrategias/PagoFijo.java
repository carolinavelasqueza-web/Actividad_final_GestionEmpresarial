package estrategias;

public class PagoFijo implements EstrategiaPago {
    @Override
    public double calcularPago(double sueldoHora) {
        // Se asume el pago de las 160 horas estándar como un salario fijo
        return sueldoHora * 160; 
    }
}