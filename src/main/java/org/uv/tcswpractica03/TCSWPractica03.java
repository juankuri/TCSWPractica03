package org.uv.tcswpractica03;

public class TCSWPractica03 {

    public static void main(String[] args) {
        System.out.println("Probando Hibernate con DAOEmpleado...");

        Empleados emp = new Empleados();
        emp.setNombre("Kuri  DAO");
        emp.setDireccion("Av. DAO");
        emp.setTelefono("1111");

        DAOEmpleado dao = new DAOEmpleado();
        boolean guardado = dao.guardar(emp);

        if (guardado) {
            System.out.println("Empleado guardado correctamente");
        } else {
            System.out.println("Error al guardar empleado");
        }

        Empleados empBuscado = (Empleados) dao.findByID(emp.getClave());
        System.out.println("Empleado encontrado: " + empBuscado.getNombre());

        empBuscado.setTelefono("9999");
        Empleados modificado = (Empleados) dao.modificar(empBuscado, empBuscado.getClave());
        System.out.println("Empleado modificado: " + modificado.getTelefono());

        dao.eliminar(empBuscado.getClave());
        System.out.println("Empleado eliminado.");
        
        
        Departamento administracion = new Departamento();
        
    }
}
