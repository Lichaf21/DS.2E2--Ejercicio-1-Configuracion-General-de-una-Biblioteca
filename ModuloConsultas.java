public final class ModuloConsultas {
    private final ConfiguracionBiblioteca configuracion;
    public ModuloConsultas(ConfiguracionBiblioteca configuracion) { this.configuracion = configuracion; }
    public String nombreInstitucion() { return configuracion.getNombreBiblioteca(); }
}
