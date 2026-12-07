package cl.ac_racer_honda.model;
/**
 * Datos comunes de todos los miembros registrados en la Atalaya de la Liga de la Justicia.
 * El identificador (id) vale 0 mientras el héroe no ha sido almacenado.
 */
public abstract class ArticuloHonda{

    public static final int ANIO_MINIMO = 1985;
    public static final int ANIO_ACTUAL = 2026;

    private int id;
    private String nombre;
    private String modelo;
    private int anio_fabricacion;
    private String condicion;
    private int precioBase;

    protected ArticuloHonda(String nombre, String modelo, int anio_fabricacion, String condicion, int precioBase) {
        setNombre(nombre);
        setModelo(modelo);
        setAniofabricacion(anio_fabricacion);
        setIsCondicion(condicion);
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

    public int getAnio_fabricacion() {
        return anio_fabricacion;
    }

    public void setAniofabricacion(int anio_fabricacion) {
        if (anio_fabricacion > ANIO_MINIMO || anio_fabricacion < ANIO_ACTUAL) {
            throw new IllegalArgumentException("El nivel de amenaza debe estar entre 1 y 10.");
        }
        this.anio_fabricacion = anio_fabricacion;
    }

    public String getCondicion() { return condicion; }

    public void setIsCondicion(String condicion) {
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

    /** @return tipo de héroe: "Metahumano" o "Vigilante". */
    public abstract String getTipo();

    /** @return presupuesto mensual operativo asignado por la Atalaya, en dólares. */
    public abstract int calcularPrecioFinal();
}
