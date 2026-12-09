package cl.ac_racer_honda.dao;

import cl.ac_racer_honda.conexion.ConexionBD;
import cl.ac_racer_honda.model.AccesorioIluminacion;
import cl.ac_racer_honda.model.ArticuloHonda;
import cl.ac_racer_honda.model.RepuestoMotorTransmision;
import cl.ac_racer_honda.model.SuspensionChasis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ArticuloDAOJdbc implements ArticuloDAO {

    private static final int TIPO_MOTOR = 1;
    private static final int TIPO_SUSPENSION = 2;
    private static final int TIPO_ACCESORIO = 3;

    @Override
    public void insertar(ArticuloHonda articulo) throws PersistenciaException {
        String sql = """
                INSERT INTO articulo (codigo, id_tipo, id_estado, id_proveedor, nombre, modelo,
                                      anio_fabricacion, condicion, precio_base,
                                      cilindrada_motor, tipo_transmision,
                                      posicion_eje, peso_kg,
                                      voltaje, es_original)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, articulo.getCodigo());
            ps.setInt(3, estadoAId(articulo.getEstado()));
            ps.setInt(4, articulo.getIdProveedor());
            ps.setString(5, articulo.getNombre());
            ps.setString(6, articulo.getModelo());
            ps.setInt(7, articulo.getAnioFabricacion());
            ps.setString(8, articulo.getCondicion());
            ps.setInt(9, articulo.getPrecioBase());

            asignarCamposPorTipo(ps, articulo, 2, 10);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se pudo guardar el artículo en la base de datos.");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    articulo.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al registrar el artículo: " + e.getMessage(), e);
        }
    }

    @Override
    public List<ArticuloHonda> listarTodos() throws PersistenciaException {
        List<ArticuloHonda> lista = new ArrayList<>();
        String sql = """
                SELECT id, codigo, id_tipo, id_estado, id_proveedor, nombre, modelo,
                       anio_fabricacion, condicion, precio_base,
                       cilindrada_motor, tipo_transmision,
                       posicion_eje, peso_kg,
                       voltaje, es_original
                FROM articulo
                ORDER BY id ASC
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String codigo = rs.getString("codigo");
                int idTipo = rs.getInt("id_tipo");
                int idEstado = rs.getInt("id_estado");
                int idProveedor = rs.getInt("id_proveedor");
                String nombre = rs.getString("nombre");
                String modelo = rs.getString("modelo");
                int anio = rs.getInt("anio_fabricacion");
                String condicion = rs.getString("condicion");
                int precioBase = rs.getInt("precio_base");

                ArticuloHonda articulo;
                if (idTipo == TIPO_MOTOR) {
                    articulo = new RepuestoMotorTransmision(
                            codigo, idProveedor, nombre, modelo, anio, condicion, precioBase,
                            rs.getInt("cilindrada_motor"),
                            rs.getString("tipo_transmision")
                    );
                } else if (idTipo == TIPO_SUSPENSION) {
                    articulo = new SuspensionChasis(
                            codigo, idProveedor, nombre, modelo, anio, condicion, precioBase,
                            rs.getString("posicion_eje"),
                            rs.getDouble("peso_kg")
                    );
                } else {
                    articulo = new AccesorioIluminacion(
                            codigo, idProveedor, nombre, modelo, anio, condicion, precioBase,
                            rs.getString("voltaje"),
                            rs.getBoolean("es_original")
                    );
                }

                articulo.setId(id);
                articulo.setEstado(idAEstado(idEstado));
                lista.add(articulo);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los artículos: " + e.getMessage(), e);
        }

        return lista;
    }

    @Override
    public void actualizar(ArticuloHonda articulo) throws PersistenciaException {
        String sql = """
                UPDATE articulo
                SET id_tipo = ?, id_estado = ?, id_proveedor = ?, nombre = ?, modelo = ?,
                    anio_fabricacion = ?, condicion = ?, precio_base = ?,
                    cilindrada_motor = ?, tipo_transmision = ?,
                    posicion_eje = ?, peso_kg = ?,
                    voltaje = ?, es_original = ?
                WHERE id = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(2, estadoAId(articulo.getEstado()));
            ps.setInt(3, articulo.getIdProveedor());
            ps.setString(4, articulo.getNombre());
            ps.setString(5, articulo.getModelo());
            ps.setInt(6, articulo.getAnioFabricacion());
            ps.setString(7, articulo.getCondicion());
            ps.setInt(8, articulo.getPrecioBase());

            asignarCamposPorTipo(ps, articulo, 1, 9);
            ps.setInt(15, articulo.getId());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el artículo para actualizar.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el artículo: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM articulo WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el artículo para eliminar.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el artículo: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existeCodigo(String codigo) throws PersistenciaException {
        String sql = "SELECT 1 FROM articulo WHERE codigo = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al verificar el código del artículo: " + e.getMessage(), e);
        }
    }

    // Método auxiliar para asignar las columnas propias de cada subtipo o dejarlas en NULL
    private void asignarCamposPorTipo(PreparedStatement ps, ArticuloHonda articulo, int idxTipo, int idxInicio)
            throws SQLException, PersistenciaException {

        if (articulo instanceof RepuestoMotorTransmision motor) {
            ps.setInt(idxTipo, TIPO_MOTOR);
            ps.setInt(idxInicio, motor.getCilindradaMotor());
            ps.setString(idxInicio + 1, motor.getTipoTransmision());
            ps.setNull(idxInicio + 2, Types.VARCHAR);
            ps.setNull(idxInicio + 3, Types.DECIMAL);
            ps.setNull(idxInicio + 4, Types.VARCHAR);
            ps.setNull(idxInicio + 5, Types.BOOLEAN);
        } else if (articulo instanceof SuspensionChasis susp) {
            ps.setInt(idxTipo, TIPO_SUSPENSION);
            ps.setNull(idxInicio, Types.INTEGER);
            ps.setNull(idxInicio + 1, Types.VARCHAR);
            ps.setString(idxInicio + 2, susp.getPosicionEje());
            ps.setDouble(idxInicio + 3, susp.getPesoKg());
            ps.setNull(idxInicio + 4, Types.VARCHAR);
            ps.setNull(idxInicio + 5, Types.BOOLEAN);
        } else if (articulo instanceof AccesorioIluminacion acc) {
            ps.setInt(idxTipo, TIPO_ACCESORIO);
            ps.setNull(idxInicio, Types.INTEGER);
            ps.setNull(idxInicio + 1, Types.VARCHAR);
            ps.setNull(idxInicio + 2, Types.VARCHAR);
            ps.setNull(idxInicio + 3, Types.DECIMAL);
            ps.setString(idxInicio + 4, acc.getVoltaje());
            ps.setBoolean(idxInicio + 5, acc.isOriginal());
        } else {
            throw new PersistenciaException("Tipo de artículo no reconocido.");
        }
    }

    private int estadoAId(String estado) {
        return switch (estado) {
            case "En revisión" -> 2;
            case "Disponible" -> 3;
            case "Agotado" -> 4;
            default -> 1; // Ingresado
        };
    }

    private String idAEstado(int idEstado) {
        return switch (idEstado) {
            case 2 -> "En revisión";
            case 3 -> "Disponible";
            case 4 -> "Agotado";
            default -> "Ingresado";
        };
    }
}
