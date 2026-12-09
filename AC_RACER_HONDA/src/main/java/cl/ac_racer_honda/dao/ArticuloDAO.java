package cl.ac_racer_honda.dao;

import cl.ac_racer_honda.model.ArticuloHonda;
import java.util.List;

public interface ArticuloDAO {
    void insertar(ArticuloHonda articulo) throws PersistenciaException;
    List<ArticuloHonda> listarTodos() throws PersistenciaException;
    void actualizar(ArticuloHonda articulo) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;
    boolean existeCodigo(String codigo) throws PersistenciaException;
} 
