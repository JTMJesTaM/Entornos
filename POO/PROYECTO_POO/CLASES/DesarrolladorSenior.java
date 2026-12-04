package POO.PROYECTO_POO.CLASES;

import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos = new ArrayList<>();

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora, boolean disponible,
            double plusEspecialidad) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
    }

    public double getPlusEspecialidad() {
        return plusEspecialidad;
    }

    public void setPlusEspecialidad(double plusEspecialidad) {
        this.plusEspecialidad = plusEspecialidad;
    }

    public ArrayList<ProyectoSoftware> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(ArrayList<ProyectoSoftware> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public void agregarProyecto(ProyectoSoftware proyecto) {
        this.listaProyectos.add(proyecto);
    }

    @Override
    public String toString() {
        return "DesarrolladorSenior [idEmpleado=" + idEmpleado + ", nombre=" + nombre + ", plusEspecialidad="
                + plusEspecialidad + ", tarifaHora=" + tarifaHora + ", disponible=" + disponible + ", listaProyectos="
                + listaProyectos + "]";
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return super.calcularCosteJornada(horas) + (horas * plusEspecialidad);
    }

    @Override
    public void mostrarFicha() {
        System.out.println(this.toString());
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return this.disponible;
    }

}
