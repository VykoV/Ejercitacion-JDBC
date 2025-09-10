package org.example.resolValliV.ejercitacion;

import java.sql.*;
import java.time.LocalDate;

public class Empleado {

    //Atributos
    private int id_empleado;
    private String apellido;
    private String nombre;
    private String cargo;
    private String tratamiento;
    private LocalDate fecha_nacimiento;
    private LocalDate  fecha_contratacion;
    private String direccion;
    private String telefono_domicilio;
    private String notas;
    private int jefe;
    private int id_localidad;

    //Constructor
    public Empleado(int id_empleado, String apellido, String nombre, String cargo, String tratamiento, LocalDate fecha_nacimiento, LocalDate fecha_contratacion, String direccion, String telefono_domicilio, String notas, int jefe, int id_localidad) {
        this.id_empleado = id_empleado;
        this.apellido = apellido;
        this.nombre = nombre;
        this.cargo = cargo;
        this.tratamiento = tratamiento;
        this.fecha_nacimiento = fecha_nacimiento;
        this.fecha_contratacion = fecha_contratacion;
        this.direccion = direccion;
        this.telefono_domicilio = telefono_domicilio;
        this.notas = notas;
        this.jefe = jefe;
        this.id_localidad = id_localidad;
    }

    //Getters
    public int getId_empleado() {
        return id_empleado;
    }
    public int getId_localidad() {
        return id_localidad;
    }

    //Getters y setters
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    public String getTratamiento() {
        return tratamiento;
    }
    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }
    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }
    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }
    public LocalDate getFecha_contratacion() {
        return fecha_contratacion;
    }
    public void setFecha_contratacion(LocalDate fecha_contratacion) {
        this.fecha_contratacion = fecha_contratacion;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getTelefono_domicilio() {
        return telefono_domicilio;
    }
    public void setTelefono_domicilio(String telefono_domicilio) {
        this.telefono_domicilio = telefono_domicilio;
    }
    public String getNotas() {
        return notas;
    }
    public void setNotas(String notas) {
        this.notas = notas;
    }
    public int getJefe() {
        return jefe;
    }
    public void setJefe(int jefe) {
        this.jefe = jefe;
    }

    // Metodo toString
    public String toString() {
        return "Empleado{" +
                "id=" + id_empleado +
                ", apellido='" + apellido + '\'' +
                ", nombre='" + nombre + '\'' +
                ", cargo='" + cargo + '\'' +
                ", tratamiento='" + tratamiento + '\'' +
                ", fecha_nacimiento=" + fecha_nacimiento +
                ", fecha_contratacion=" + fecha_contratacion +
                ", direccion='" + direccion + '\'' +
                ", telefono_domicilio='" + telefono_domicilio + '\'' +
                ", notas='" + notas + '\'' +
                ", jefe='" + jefe + '\'' +
                ", id_localidad=" + id_localidad + '\'' +
                '}';
    }

    //Metodo obtener todos los empleados
    public static void obtenerEmpleados() {
        String sql = "SELECT empleado.apellido AS apellido, empleado.nombre AS nombre, empleado.jefe AS jefe, localidad.nombre AS localidad_nombre " +
                "FROM public.empleado join localidad on (empleado.id_localidad=localidad.id_localidad) " +
                "order by id_empleado ASC;";

        try (Connection conn = Conexion.obtenerConexion();
            PreparedStatement emp = conn.prepareStatement(sql)) {
            ResultSet rs = emp.executeQuery();

            int contador = 0;
            while (rs.next()) {
                String apellido = rs.getString("apellido");
                String nombre = rs.getString("nombre");
                String jefe = rs.getString("jefe");
                String loc = rs.getString("localidad_nombre");
                System.out.println(apellido + "  " + nombre + "  " + jefe + "  " + loc);
                contador++;
            }
            if (contador == 0) {
                System.out.println("(Sin resultados)");
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener la lista de empleados: " + e.getMessage());
        }
    }

    //Metodo Obtener un empleado
    public static Empleado obtenerEmpleado(int id){
        String sql = "SELECT empleado.id_empleado AS ID, " +
                "empleado.apellido AS Apellido," +
                "empleado.nombre AS Nombre, " +
                "empleado.cargo AS Cargo, " +
                "empleado.tratamiento AS Tratamiento, " +
                "empleado.fecha_nacimiento AS FechaNacimiento, " +
                "empleado.fecha_contratacion AS FechaContratacion, " +
                "empleado.direccion AS Direccion, " +
                "empleado.telefono_domicilio AS TelefonoDomicilio, " +
                "empleado.notas AS Notas, " +
                "empleado.jefe AS Jefe, " +
                "empleado.id_localidad AS IdLocalidad, "+
                "localidad.nombre AS Localidad\n" +
                "FROM public.empleado " +
                "join public.localidad on (empleado.id_localidad=localidad.id_localidad)" +
                "WHERE empleado.id_empleado = ?;"; //Nota: El "AS -nombre de la columna-" Esta al pedo... Pero es buena practica(?

        try (Connection conn = Conexion.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                LocalDate fechaNac  = rs.getDate("FechaNacimiento").toLocalDate();
                LocalDate fechaCont = rs.getDate("FechaContratacion").toLocalDate();
                return new Empleado(
                        rs.getInt("ID"),
                        rs.getString("Apellido"),
                        rs.getString("Nombre"),
                        rs.getString("cargo"),
                        rs.getString("tratamiento"),
                        fechaNac,
                        fechaCont,
                        rs.getString("Direccion"),
                        rs.getString("TelefonoDomicilio"),
                        rs.getString("Notas"),
                        rs.getInt("Jefe"),
                        rs.getInt("IdLocalidad")
                        );

            } else {
                System.out.println("No se encontró un empleado con ID: " + id);
                return null;
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener empleado: " + e.getMessage());
            return null;
        }
    }

    //Metodo Obtener ultimo Id
    public static int  obtenerUltimoId(){
        String sql = "SELECT COALESCE(MAX(id_empleado),0) FROM public.empleado";
        try (Connection cn = Conexion.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error al obtener último id: " + e.getMessage());
        }
        return 0;
    }

    //Metodo Agregar empleado
    public static void agregarEmpleado(Empleado empleado){
        String sql = "INSERT INTO public.empleado\n" +
                "(id_empleado, apellido, nombre, cargo, tratamiento, fecha_nacimiento, fecha_contratacion, direccion, telefono_domicilio, notas, jefe, id_localidad)\n" +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";

        try {
            Connection conn = Conexion.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,  empleado.getId_empleado());
            ps.setString(2,  empleado.getApellido());
            ps.setString(3,  empleado.getNombre());
            ps.setString(4,  empleado.getCargo());
            ps.setString(5,  empleado.getTratamiento());
            ps.setDate(6,  Date.valueOf(empleado.getFecha_nacimiento()));
            ps.setDate(7,  Date.valueOf(empleado.getFecha_contratacion()));
            ps.setString(8,  empleado.getDireccion());
            ps.setString(9,  empleado.getTelefono_domicilio());
            ps.setString(10, empleado.getNotas());
            ps.setInt(11, empleado.getJefe());
            ps.setInt(12, empleado.getId_localidad());

            int filas = ps.executeUpdate();
            System.out.println("Insertado correctamente (" + filas + " fila/s)");
            conn.close();
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
        }
    }

    //Metodo Actualizar empleado
    public static void actualizarEmpleado(Empleado empleado){
        String sql =
                "UPDATE public.empleado\n" +
                        "SET apellido=?, nombre=?, cargo=?, tratamiento=?, fecha_nacimiento=?, fecha_contratacion=?, direccion=?, telefono_domicilio=?, notas=?, jefe=?, id_localidad=?\n" +
                        "WHERE id_empleado=?;";
        try {
            Connection conn = Conexion.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,  empleado.getApellido());
            ps.setString(2,  empleado.getNombre());
            ps.setString(3,  empleado.getCargo());
            ps.setString(4,  empleado.getTratamiento());
            ps.setDate(5,  Date.valueOf(empleado.getFecha_nacimiento()));
            ps.setDate(6,  Date.valueOf(empleado.getFecha_contratacion()));
            ps.setString(7,  empleado.getDireccion());
            ps.setString(8,  empleado.getTelefono_domicilio());
            ps.setString(9, empleado.getNotas());
            ps.setInt(10, empleado.getJefe());
            ps.setInt(11, empleado.getId_localidad());

            ps.setInt(12,  empleado.getId_empleado());

            int filas = ps.executeUpdate();
            System.out.println("Empleado actualizado (" + filas + " fila/s)");
            conn.close();
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    //Metodo Eliminar empleado
    public static void eliminarEmpleado(int id){
        String sql =
                "DELETE FROM public.empleado\n" +
                "WHERE id_empleado=?";
        try {
            Connection conn = Conexion.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            System.out.println("Empleado eliminado (" + filas + " fila/s)");
            conn.close();
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}
