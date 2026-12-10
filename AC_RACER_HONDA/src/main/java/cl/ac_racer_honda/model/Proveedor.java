package cl.ac_racer_honda.model;

public class Proveedor {

    private int id;
    private String rut;
    private String nombre;
    private String telefono;
    private String sucursal;

    public Proveedor(String rut, String nombre, String telefono, String sucursal) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
        setSucursal(sucursal);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío.");
        }
        String limpio = rut.trim().toUpperCase();
        int guion = limpio.indexOf('-');
        if (guion < 7 || guion > 8 || guion != limpio.length() - 2) {
            throw new IllegalArgumentException("El RUT debe tener el formato 12345678-5 (sin puntos y con guion).");
        }
        for (int i = 0; i < guion; i++) {
            if (!Character.isDigit(limpio.charAt(i))) {
                throw new IllegalArgumentException("El RUT solo puede contener dígitos antes del guion.");
            }
        }
        char verificador = limpio.charAt(limpio.length() - 1);
        if (!Character.isDigit(verificador) && verificador != 'K') {
            throw new IllegalArgumentException("El dígito verificador debe ser un número o 'K'.");
        }
        this.rut = limpio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }
        String limpio = telefono.trim();
        if (limpio.length() != 9) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente " + 9 + " dígitos.");
        }
        for (int i = 0; i < limpio.length(); i++) {
            if (!Character.isDigit(limpio.charAt(i))) {
                throw new IllegalArgumentException("El teléfono solo puede contener dígitos.");
            }
        }
        this.telefono = limpio;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        if (sucursal == null || sucursal.isBlank()) {
            throw new IllegalArgumentException("La sucursal no puede estar vacía.");
        }
        String normalizada = sucursal.trim();
        if (normalizada.equalsIgnoreCase("Santiago")) {
            this.sucursal = "Santiago";
        } else if (normalizada.equalsIgnoreCase("Rancagua")) {
            this.sucursal = "Rancagua";
        } else {
            throw new IllegalArgumentException("La sucursal debe ser 'Santiago' o 'Rancagua'.");
        }
    }
}