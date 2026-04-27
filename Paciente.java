public class Paciente {
    private String nombreCompleto;
    private String id;
    private String tipoSeguro;
    private int edad;
    private double costoConsulta;
    private int numConsultas;
    private int prioridad;

    public Paciente(String nombre, String id, String seguro, int edad, double costo, int consultas, int prioridad) {
        this.nombreCompleto = nombre;
        this.id = id;
        this.tipoSeguro = seguro; // Basico, Premium, SinSeguro
        setEdad(edad);
        setCostoConsulta(costo);
        setNumConsultas(consultas);
        setPrioridad(prioridad);
    }

    // Validaciones en Setters
    public void setEdad(int edad) {
        this.edad = (edad > 0) ? edad : 1;
    }

    public void setCostoConsulta(double costo) {
        this.costoConsulta = (costo > 0) ? costo : 0;
    }

    public void setNumConsultas(int n) {
        this.numConsultas = (n >= 0) ? n : 0;
    }

    public void setPrioridad(int p) {
        this.prioridad = (p >= 1 && p <= 5) ? p : 1;
    }

    // Lógica de Negocio
    public double calcularCostoTotal() {
        double subtotal = costoConsulta * numConsultas;
        double descuento = 0;

        if (tipoSeguro.equalsIgnoreCase("Basico")) descuento = 0.10;
        else if (tipoSeguro.equalsIgnoreCase("Premium")) descuento = 0.20;

        return subtotal * (1 - descuento);
    }

    public String clasificarPrioridad() {
        if (prioridad >= 4) return "Alta prioridad";
        if (prioridad >= 2) return "Prioridad media";
        return "Prioridad baja";
    }

    public String obtenerMensajeAtencion() {
        if (prioridad >= 4) return "Atención inmediata requerida";
        if (prioridad >= 2) return "Seguimiento necesario";
        return "Control regular";
    }

    public void generarReporte() {
        System.out.println("++++++++ REPORTE MÉDICO ++++++++");
        System.out.println("Paciente: " + nombreCompleto + " | ID: " + id);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Seguro: " + tipoSeguro);
        System.out.println("Nivel de Prioridad: " + prioridad + " (" + clasificarPrioridad() + ")");
        System.out.println("Estado: " + obtenerMensajeAtencion());
        System.out.println("--------------------------------");
        System.out.println("Costo Final a Pagar: $" + String.format("%.2f", calcularCostoTotal()));
        System.out.println("++++++++++++++++++++++++++++++++\n");
    }
}