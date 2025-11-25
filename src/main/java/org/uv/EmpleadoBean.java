package org.uv;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named("empleadoBean")
@ViewScoped
public class EmpleadoBean {
    private Empleado seleccionado;

    public EmpleadoBean() {
        seleccionado = new Empleado();
    }

    // getters y setters
    public Empleado getSeleccionado() { 
        return seleccionado; 
    }

    public void setSeleccionado(Empleado seleccionado) {
        this.seleccionado = seleccionado; 
    }
}
