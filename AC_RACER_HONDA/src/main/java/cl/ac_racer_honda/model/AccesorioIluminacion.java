package cl.ac_racer_honda.model;

public class AccesorioIluminacion extends ArticuloHonda implements AplicaGarantia {
    private String voltaje;
    private boolean original;

    public AccesorioIluminacion(String codigo, int idProveedor, String nombre, String modelo, int anioFabricacion, String condicion, int precioBase, String voltaje, boolean original) {
        super(codigo, idProveedor, nombre, modelo, anioFabricacion, condicion, precioBase);
        setVoltaje(voltaje);
        setOriginal(original);
    }

    public String getVoltaje() {
        return voltaje;
    }

    public void setVoltaje(String voltaje) {
        if (voltaje == null || voltaje.isBlank()) {
            throw new IllegalArgumentException("El voltaje no puede estar vacío.");
        }
        String normalizada = voltaje.trim();
        if (normalizada.equalsIgnoreCase("12V")) {
            this.voltaje = "12V";
        } else if (normalizada.equalsIgnoreCase("24V")) {
            this.voltaje = "24V";
        } else if (normalizada.equalsIgnoreCase("No aplica") || normalizada.equalsIgnoreCase("NoAplica")) {
            this.voltaje = "No aplica";
        } else {
            throw new IllegalArgumentException("El voltaje debe ser '12V', '24V' o 'No aplica'.");
        }
    }

    public boolean isOriginal() {
        return original;
    }

    public String getOriginalTexto() {
            if (original) {
                return "Si";
            } else {
                return "No";
            }
        }

    public void setOriginal(boolean original) {
        this.original = original;
    }

    public void setOriginalTexto(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Debe indicar si es original ('Si' o 'No').");
        }
        String normalizada = valor.trim();
        if (normalizada.equalsIgnoreCase("Si") || normalizada.equalsIgnoreCase("Sí")) {
            this.original = true;
        } else if (normalizada.equalsIgnoreCase("No")) {
            this.original = false;
        } else {
            throw new IllegalArgumentException("El valor de original debe ser 'Si' o 'No'.");
        }
    }

    @Override
    public String getTipo() {
        return "Accesorio/Iluminación";
    }

    @Override
    public int calcularPrecioFinal() {
        int base = getPrecioBase();
        if (original) {
            return base + 12000;
        }
        if (base > 20000) {
            return base - 5000;
        }
        return base;
    }

    @Override
    public int calcularMesesGarantia() {
            if (original) {
                return 12;
            } else {
                return 3;
            }
    }
}