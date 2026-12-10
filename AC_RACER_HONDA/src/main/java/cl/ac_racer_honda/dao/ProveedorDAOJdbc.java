package cl.ac_racer_honda.dao;

import cl.ac_racer_honda.conexion.ConexionBD;
import cl.ac_racer_honda.model.Proveedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAOJdbc implements ProveedorDAO {

    @Override
    public List<Proveedor> listarTodos() throws PersistenciaException {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT id, rut, nombre, telefono, sucursal FROM proveedor ORDER BY nombre ASC";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Proveedor p = new Proveedor(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("sucursal")
                );
                p.setId(rs.getInt("id"));
                lista.add(p);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los proveedores: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public void insertar(Proveedor proveedor) throws PersistenciaException {
        String sql = "INSERT INTO proveedor (rut, nombre, telefono, sucursal) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, proveedor.getRut());
            ps.setString(2, proveedor.getNombre());
            ps.setString(3, proveedor.getTelefono());
            ps.setString(4, proveedor.getSucursal());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new PersistenciaException("No se pudo guardar el proveedor en la base de datos.");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    proveedor.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al registrar el proveedor: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existeRut(String rut) throws PersistenciaException {
        String sql = "SELECT 1 FROM proveedor WHERE rut = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al verificar el RUT del proveedor: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Proveedor proveedor) throws PersistenciaException {
        String sql = "UPDATE proveedor SET nombre = ?, telefono = ?, sucursal = ? WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getTelefono());
            ps.setString(3, proveedor.getSucursal());
            ps.setInt(4, proveedor.getId());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el proveedor para actualizar.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el proveedor: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM proveedor WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el proveedor para eliminar.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el proveedor: " + e.getMessage(), e);
        }
    }
}
