public final class ConfiguracionBiblioteca {
    private static final ConfiguracionBiblioteca INSTANCIA = new ConfiguracionBiblioteca();
    private String nombreBiblioteca = "Biblioteca Popular Sarmiento";
    private int maximoLibrosPorSocio = 5;
    private int plazoDevolucionDias = 21;
    private ConfiguracionBiblioteca() { }
    public static ConfiguracionBiblioteca getInstancia() { return INSTANCIA; }

    public synchronized String getNombreBiblioteca() { return nombreBiblioteca; }
    public synchronized int getMaximoLibrosPorSocio() { return maximoLibrosPorSocio; }
    public synchronized int getPlazoDevolucionDias() { return plazoDevolucionDias; }
    public synchronized void setNombreBiblioteca(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacío");
        nombreBiblioteca = nombre.trim();
    }
    public synchronized void setMaximoLibrosPorSocio(int maximo) {
        if (maximo <= 0) throw new IllegalArgumentException("El máximo debe ser positivo");
        maximoLibrosPorSocio = maximo;
    }
    public synchronized void setPlazoDevolucionDias(int dias) {
        if (dias <= 0) throw new IllegalArgumentException("El plazo debe ser positivo");
        plazoDevolucionDias = dias;
    }
}
