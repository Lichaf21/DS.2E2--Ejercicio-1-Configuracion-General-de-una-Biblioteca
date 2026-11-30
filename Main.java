public class Main {
    public static void main(String[] args) {
        ConfiguracionBiblioteca configuracion = ConfiguracionBiblioteca.getInstancia();
        ModuloPrestamos prestamos = new ModuloPrestamos(configuracion);
        ModuloConsultas consultas = new ModuloConsultas(ConfiguracionBiblioteca.getInstancia());
        System.out.println("Préstamos: " + prestamos.reglasDePrestamo());
        configuracion.setNombreBiblioteca("Biblioteca Central del Parque");
        configuracion.setMaximoLibrosPorSocio(7);
        configuracion.setPlazoDevolucionDias(28);
        System.out.println("Consultas ven el cambio: " + consultas.nombreInstitucion());
        System.out.println("Reglas actualizadas: " + prestamos.reglasDePrestamo());
        System.out.println("Identidad compartida: "
                + (ConfiguracionBiblioteca.getInstancia() == configuracion));
    }
}
