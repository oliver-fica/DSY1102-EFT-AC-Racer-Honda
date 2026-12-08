package cl.ac_racer_honda.model;

public abstract class ArticuloHonda{

    public static final int ANIO_MINIMO = 1985;
    public static final int ANIO_ACTUAL = 2026;

    private int id;
    private String codigo;
    private String estado = "Ingresado";
    private String nombre;
    private String modelo;
    private int anioFabricacion;
    private String condicion;
    private int precioBase;
    private int idProveedor;


    protected ArticuloHonda(String codigo, int idProveedor, String nombre, String modelo, int anioFabricacion, String condicion, int precioBase) {
        setCodigo(codigo);
        setIdProveedor(idProveedor);
        setNombre(nombre);
        setModelo(modelo);
        setAnioFabricacion(anioFabricacion);
        setCondicion(condicion);
        setPrecioBase(precioBase);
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (this.codigo != null) {
            throw new IllegalStateException("El código no puede modificarse una vez registrado.");
        }
        if (!codigoValido(codigo)) {
            throw new IllegalArgumentException("El código debe tener el formato ACR-#### (4 dígitos).");
        }
        this.codigo = codigo;
    }

    public static boolean codigoValido(String codigo) {
        if (codigo == null || codigo.length() != 8 || !codigo.startsWith("ACR-")) {
            return false;
        }
        for (int i = 4; i < 8; i++) {
            if (!Character.isDigit(codigo.charAt(i))) return false;
        }
        return true;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        if (idProveedor <= 0) {
            throw new IllegalArgumentException("Debe asociar un proveedor válido.");
        }
        this.idProveedor = idProveedor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }
        String normalizado = estado.trim();
        if (normalizado.equalsIgnoreCase("Ingresado")) {
            this.estado = "Ingresado";
        } else if (normalizado.equalsIgnoreCase("En revisión") || normalizado.equalsIgnoreCase("En revision")) {
            this.estado = "En revisión";
        } else if (normalizado.equalsIgnoreCase("Disponible")) {
            this.estado = "Disponible";
        } else if (normalizado.equalsIgnoreCase("Agotado")) {
            this.estado = "Agotado";
        } else {
            throw new IllegalArgumentException(
                    "El estado debe ser 'Ingresado', 'En revisión', 'Disponible' o 'Agotado'.");
        }
    }

    public void avanzarEstado() {
        if (estado.equals("Ingresado")) {
            estado = "En revisión";
        } else if (estado.equals("En revisión")) {
            estado = "Disponible";
        } else if (estado.equals("Disponible")) {
            estado = "Agotado";
        } else {
            throw new IllegalStateException("El artículo ya está en el último estado (Agotado).");
        }
    }

    public boolean estaAgotado() {
        return estado.equals("Agotado");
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

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        if (anioFabricacion < ANIO_MINIMO || anioFabricacion > ANIO_ACTUAL) {
            throw new IllegalArgumentException("El año de fabricación debe estar entre 1985 y 2026");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public String getCondicion() { return condicion; }

    public void setCondicion(String condicion) {
        if (condicion == null || condicion.isBlank()) {
            throw new IllegalArgumentException("La condición no puede estar vacía.");
        }
        String normalizada = condicion.trim();
        if (normalizada.equalsIgnoreCase("Nuevo")) {
            this.condicion = "Nuevo";
        } else if (normalizada.equalsIgnoreCase("Importado")) {
            this.condicion = "Importado";
        } else {
            throw new IllegalArgumentException("La condición debe ser 'Nuevo' o 'Importado'.");
        }
    }

    public int getPrecioBase() { return precioBase; }

    public void setPrecioBase(int precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser un entero mayor que 0.");
        }
        this.precioBase = precioBase;
    }

    public abstract String getTipo();

    public abstract int calcularPrecioFinal();
}
