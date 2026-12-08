package cl.ac_racer_honda.model;

public class RepuestoMotorTransmision extends ArticuloHonda implements AplicaGarantia {
    public static final int CILINDRADA_MINIMA = 1000;
    public static final int CILINDRADA_MAXIMA = 3500;

    private int cilindradaMotor;
    private String tipoTransmision;

    public RepuestoMotorTransmision(String codigo, int idProveedor,String nombre, String modelo, int anioFabricacion, String condicion, int precioBase, int cilindradaMotor, String tipoTransmision) {
        super(codigo,idProveedor,nombre,modelo,anioFabricacion,condicion,precioBase);
        setCilindradaMotor(cilindradaMotor);
        setTipoTransmision(tipoTransmision);
    }

    public int getCilindradaMotor(){
        return cilindradaMotor;
    }

    public void setCilindradaMotor(int cilindradaMotor) {
        if (cilindradaMotor < CILINDRADA_MINIMA || cilindradaMotor > CILINDRADA_MAXIMA) {
            throw new IllegalArgumentException(
                    "La cilindrada del motor debe estar entre " + CILINDRADA_MINIMA + " y " + CILINDRADA_MAXIMA + " cc."
            );
        }
        this.cilindradaMotor = cilindradaMotor;
    }

    public String getTipoTransmision() {
        return tipoTransmision;
    }

    public void setTipoTransmision(String tipoTransmision) {
        if (tipoTransmision == null || tipoTransmision.isBlank()) {
            throw new IllegalArgumentException("El tipo de transmisión no puede estar vacío.");
        }
        String normalizada = tipoTransmision.trim();
        if (normalizada.equalsIgnoreCase("Mecánica") || normalizada.equalsIgnoreCase("Mecanica")) {
            this.tipoTransmision = "Mecánica";
        } else if (normalizada.equalsIgnoreCase("Automática") || normalizada.equalsIgnoreCase("Automatica")) {
            this.tipoTransmision = "Automática";
        } else if (normalizada.equalsIgnoreCase("Ambas")) {
            this.tipoTransmision = "Ambas";
        } else {
            throw new IllegalArgumentException("El tipo de transmisión debe ser 'Mecánica', 'Automática' o 'Ambas'.");
        }
    }

    @Override
    public String getTipo() {
        return "Repuesto Motor/Transmisión";
    }

    @Override
    public int calcularPrecioFinal() {
        int total = getPrecioBase();
        if (cilindradaMotor > 2000) {
            total += 15000;
        }
        if ("Importado".equalsIgnoreCase(getCondicion())) {
            total += 8000;
        }
        return total;
    }

    @Override
    public int calcularMesesGarantia() {
        if ("Nuevo".equalsIgnoreCase(getCondicion())) {
            return 12;
        } else {
            return 6;
        }
    }
}
