package com.espe.dao;

import com.espe.model.Proveedor;
import java.util.List;

public interface IProveedorDAO {
    void crear(Proveedor p);
    Proveedor obtenerPorId(Long id);
    List<Proveedor> listarTodos();
    void actualizar(Proveedor p);
    void eliminar(Long id);
}
