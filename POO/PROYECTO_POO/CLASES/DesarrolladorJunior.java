package POO.PROYECTO_POO.CLASES;

public class DesarrolladorJunior extends Empleado {
    private String tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora, boolean disponible,
            String tutorAsignado) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return proyectosActuales >= 1 ? false : true;
    }

    @Override
    public String toString() {
        return "DesarrolladorJunior [idEmpleado=" + idEmpleado + ", tutorAsignado=" + tutorAsignado + ", nombre="
                + nombre + ", proyectoAsignado=" + proyectoAsignado + ", tarifaHora=" + tarifaHora + ", disponible="
                + disponible + "]";
    }

    @Override
    public void mostrarFicha() {
        System.out.println(this.toString());
    }
}