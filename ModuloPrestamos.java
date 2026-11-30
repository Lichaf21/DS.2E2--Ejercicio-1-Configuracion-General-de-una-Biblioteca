public final class ModuloPrestamos {
    private final ConfiguracionBiblioteca configuracion;
    public ModuloPrestamos(ConfiguracionBiblioteca configuracion) { this.configuracion = configuracion; }
    public String reglasDePrestamo() {
        return configuracion.getNombreBiblioteca() + ": máximo " + configuracion.getMaximoLibrosPorSocio()
                + " libros, devolución en " + configuracion.getPlazoDevolucionDias() + " días";
    }
}
