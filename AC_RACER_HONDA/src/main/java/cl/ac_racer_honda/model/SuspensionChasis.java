package cl.ac_racer_honda.model;

public class SuspensionChasis extends ArticuloHonda {
    public static final double PESO_MINIMO = 0.0;
    public static final double PESO_MAXIMO = 80.0;

    private String posicionEje;
    private double pesoKg;

    public SuspensionChasis(String codigo, int idProveedor, String nombre, String modelo, int anioFabricacion, String condicion, int precioBase, String posicionEje, double pesoKg) {
        super(codigo, idProveedor, nombre, modelo, anioFabricacion, condicion, precioBase);
        setPosicionEje(posicionEje);
        setPesoKg(pesoKg);
    }

    public String getPosicionEje() {
        return posicionEje;
    }

    public void setPosicionEje(String posicionEje) {
        if (posicionEje == null || posicionEje.isBlank()) {
            throw new IllegalArgumentException("La posición del eje no puede estar vacía.");
        }
        String normalizada = posicionEje.trim();
        if (normalizada.equalsIgnoreCase("Delantero")) {
            this.posicionEje = "Delantero";
        } else if (normalizada.equalsIgnoreCase("Trasero")) {
            this.posicionEje = "Trasero";
        } else if (normalizada.equalsIgnoreCase("Ambos")) {
            this.posicionEje = "Ambos";
        } else {
            throw new IllegalArgumentException("La posición del eje debe ser 'Delantero', 'Trasero' o 'Ambos'.");
        }
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg <= PESO_MINIMO || pesoKg > PESO_MAXIMO) {
            throw new IllegalArgumentException(
                    "El peso en kg debe ser mayor a 0 y hasta " + PESO_MAXIMO + " kg."
            );
        }
        this.pesoKg = pesoKg;
    }

    @Override
    public String getTipo() {
        return "Suspensión/Chasis";
    }

    @Override
    public int calcularPrecioFinal() {
        int total = (int)(getPrecioBase() + (pesoKg * 2500.0));
        if ("Importado".equalsIgnoreCase(getCondicion())) {
            total += 10000;
        }
        return total;
    }
}
