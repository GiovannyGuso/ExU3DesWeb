package com.espe.controller;

import com.espe.dao.IProveedorDAO;
import com.espe.dao.ProveedorDAOImpl;
import com.espe.model.Proveedor;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class ProveedorBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private final IProveedorDAO dao = new ProveedorDAOImpl();

    private Proveedor proveedor = new Proveedor();
    private List<Proveedor> lista = new ArrayList<>();

    @PostConstruct
    public void init() {
        cargarLista();
    }

    public void cargarLista() {
        lista = dao.listarTodos();
    }

    // Crear
    public String guardar() {
        try {
            dao.crear(proveedor);
            facesInfo("Proveedor registrado con éxito");
            proveedor = new Proveedor();     // limpiar form
            cargarLista();
            return null;
        } catch (Exception e) {
            facesError("Error al guardar: " + e.getMessage());
            return null;
        }
    }

    // Navegar a editar
    public String editar(Long id) {
        Proveedor p = dao.obtenerPorId(id);
        if (p != null) {
            this.proveedor = p;
            return "editarProveedor.xhtml?faces-redirect=true";
        }
        facesError("No se encontró el proveedor con id " + id);
        return null;
    }

    // Update
    public String actualizar() {
        try {
            dao.actualizar(proveedor);
            facesInfo("Proveedor actualizado");
            cargarLista();
            return "gestionProveedores.xhtml?faces-redirect=true";
        } catch (Exception e) {
            facesError("Error al actualizar: " + e.getMessage());
            return null;
        }
    }

    // Delete
    public void eliminar(Long id) {
        dao.eliminar(id);
        facesInfo("Proveedor eliminado");
        cargarLista();
    }

    // UI helpers
    private void facesInfo(String m) {
        FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, m, null));
    }

    private void facesError(String m) {
        FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, m, null));
    }

    // Getters/Setters
    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

    public List<Proveedor> getLista() { return lista; }
    public void setLista(List<Proveedor> lista) { this.lista = lista; }
}
