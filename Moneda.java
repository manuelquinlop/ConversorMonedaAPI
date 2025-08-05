public class Moneda {
    private String monedaOrigen;
    private String monedaDestino;
    private double cantidad;
    private double tasaCambio;
    private double resultado;

    public Moneda(String monedaOrigen, String monedaDestino, double cantidad, double tasaCambio) {
        this.monedaOrigen = monedaOrigen;
        this.monedaDestino = monedaDestino;
        this.cantidad = cantidad;
        this.tasaCambio = tasaCambio;
        this.resultado = cantidad * tasaCambio;
    }

    public String getResumen() {
        return cantidad + " " + monedaOrigen + " equivale a " + resultado + " " + monedaDestino;
    }

    public double getResultado() {
        return resultado;
    }

    // Getters si los necesitas...
}