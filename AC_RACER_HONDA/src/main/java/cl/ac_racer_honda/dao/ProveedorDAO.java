package cl.ac_racer_honda.dao;

import cl.ac_racer_honda.model.Proveedor;
import java.util.List;

public interface ProveedorDAO {
    void insertar(Proveedor proveedor) throws PersistenciaException;
    List<Proveedor> listarTodos() throws PersistenciaException;
    boolean existeRut(String rut) throws PersistenciaException;
    void actualizar(Proveedor proveedor) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;
}
