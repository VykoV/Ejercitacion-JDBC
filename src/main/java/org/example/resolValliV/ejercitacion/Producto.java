package org.example.resolValliV.ejercitacion;

import java.sql.*;
import java.time.LocalDate;

public class Producto {
//atributos
    private int id_producto;
    private String nombre_producto;
    private int id_categoria;
    private String cantidad_por_unidad;
    private int precio_unidad;
    private int unidades_en_existencia;
    private int unidades_en_pedido;
    private int nivel_nuevo_pedido;
    private boolean suspendido;
    private int id_proveedor;

//constructor
    public Producto(int id_producto, String nombre_producto, int id_categoria, String cantidad_por_unidad, int precio_unidad, int unidades_en_existencia, int unidades_en_pedido, int nivel_nuevo_pedido, boolean suspendido, int id_proveedor) {
        this.id_producto = id_producto;
        this.nombre_producto = nombre_producto;
        this.id_categoria = id_categoria;
        this.cantidad_por_unidad = cantidad_por_unidad;
        this.precio_unidad = precio_unidad;
        this.unidades_en_existencia = unidades_en_existencia;
        this.unidades_en_pedido = unidades_en_pedido;
        this.nivel_nuevo_pedido = nivel_nuevo_pedido;
        this.suspendido = suspendido;
        this.id_proveedor = id_proveedor;
    }

    //getters
    public int getId_producto() {
        return id_producto;
    }
    public String getNombre_producto() {
        return nombre_producto;
    }
    public int getId_categoria() {
        return id_categoria;
    }
    public String getCantidad_por_unidad() {
        return cantidad_por_unidad;
    }
    public int getPrecio_unidad() {
        return precio_unidad;
    }
    public int getUnidades_en_existencia() {
        return unidades_en_existencia;
    }
    public int getUnidades_en_pedido() {
        return unidades_en_pedido;
    }
    public int getNivel_nuevo_pedido() {
        return nivel_nuevo_pedido;
    }
    public boolean isSuspendido() {
        return suspendido;
    }
    public int getId_proveedor() {
        return id_proveedor;
    }

    // Metodo toString
    @Override
    public String toString() {
        return "Producto{" +
                "id_producto=" + id_producto +
                ", nombre_producto='" + nombre_producto + '\'' +
                ", id_categoria=" + id_categoria +
                ", cantidad_por_unidad='" + cantidad_por_unidad + '\'' +
                ", precio_unidad=" + precio_unidad +
                ", unidades_en_existencia=" + unidades_en_existencia +
                ", unidades_en_pedido=" + unidades_en_pedido +
                ", nivel_nuevo_pedido=" + nivel_nuevo_pedido +
                ", suspendido=" + suspendido +
                ", id_proveedor=" + id_proveedor +
                '}';
    }

    //metodo obtener productos
    public static void obtenerProductos(){
        String sql ="SELECT producto.nombre_producto, " +
                "categoria.nombre_categoria, " +
                "producto.cantidad_por_unidad, " +
                "producto.precio_unidad, " +
                "producto.unidades_en_existencia, " +
                "producto.unidades_en_pedido, " +
                "producto.nivel_nuevo_pedido, " +
                "producto.suspendido, " +
                "proveedor.nombre_proveedor\n" +
                "FROM public.producto " +
                "join public.categoria on (producto.id_categoria=categoria.id_categoria)" +
                "join public.proveedor on (producto.id_proveedor=proveedor.id_proveedor);" ;
        try (Connection conn = Conexion.obtenerConexion();
             PreparedStatement prod = conn.prepareStatement(sql)) {
            ResultSet rs = prod.executeQuery();

            int contador = 0;
            while (rs.next()) {
                String Producto = rs.getString("nombre_producto");
                String Categoria = rs.getString("nombre_categoria");
                String Cantidad_por_unidad = rs.getString("cantidad_por_unidad");
                String Precio_unidad = rs.getString("precio_unidad");
                String unidades_en_existencia = rs.getString("unidades_en_existencia");
                String unidades_en_pedido = rs.getString("unidades_en_pedido");
                String Nivel_nuevo_pedido = rs.getString("nivel_nuevo_pedido");
                String Suspendido = rs.getString("suspendido");
                String nombre_proveedor = rs.getString("nombre_proveedor");

                System.out.println(Producto + "  " + Categoria + "  " + Cantidad_por_unidad + "  " + Precio_unidad + "  " + unidades_en_existencia+ "  " +unidades_en_pedido+ "  " +Nivel_nuevo_pedido+ "  " +Suspendido+ "  "+ nombre_proveedor);
                contador++;
            }
            if (contador == 0) {
                System.out.println("(Sin resultados)");
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener la lista de productos: " + e.getMessage());
        }
    }

    //metodo obtener producto x id
    public static Producto obtenerProducto(int id){
        String sql ="SELECT producto.id_producto, producto.nombre_producto, " +
                "producto.cantidad_por_unidad, producto.precio_unidad, " +
                "producto.unidades_en_existencia, producto.unidades_en_pedido, " +
                "producto.nivel_nuevo_pedido, producto.suspendido, " +
                "producto.id_categoria, producto.id_proveedor, " +
                "categoria.nombre_categoria, proveedor.nombre_proveedor\n" +
                "FROM public.producto " +
                "join public.categoria on (producto.id_categoria=categoria.id_categoria) " +
                "join public.proveedor on (producto.id_proveedor=proveedor.id_proveedor) " +
                "WHERE producto.id_producto= ?;";

        try (Connection conn = Conexion.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Producto(
                        rs.getInt("id_producto"),
                        rs.getString("nombre_producto"),
                        rs.getInt("id_categoria"),
                        rs.getString("cantidad_por_unidad"),
                        rs.getInt("precio_unidad"),
                        rs.getInt("unidades_en_existencia"),
                        rs.getInt("unidades_en_pedido"),
                        rs.getInt("nivel_nuevo_pedido"),
                        rs.getBoolean("suspendido"),
                        rs.getInt("id_proveedor")
                );

            } else {
                System.out.println("No se encontró un producto con ID: " + id);
                return null;
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener producto: " + e.getMessage());
            return null;
        }
    }

    public static int obtenerUltimoId(){
        String sql = "SELECT COALESCE(MAX(id_producto),0) FROM public.producto";
        try (Connection cn = Conexion.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error al obtener último id: " + e.getMessage());
        }
        return 0;
    }

    public static void agregarProducto(Producto producto){
        String sql = "INSERT INTO public.producto\n" +
                "(id_producto, nombre_producto, id_categoria, cantidad_por_unidad, " +
                "precio_unidad, unidades_en_existencia, unidades_en_pedido, nivel_nuevo_pedido, suspendido, id_proveedor)\n" +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";

        try {
            Connection conn = Conexion.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,  producto.getId_producto());
            ps.setString(2, producto.getNombre_producto());
            ps.setInt(3,  producto.getId_categoria());
            ps.setString(4, producto.getCantidad_por_unidad());
            ps.setInt(5,  producto.getPrecio_unidad());
            ps.setInt(6,  producto.getUnidades_en_existencia());
            ps.setInt(7,  producto.getUnidades_en_pedido());
            ps.setInt(8,  producto.getNivel_nuevo_pedido());
            ps.setBoolean(9, producto.isSuspendido());
            ps.setInt(10, producto.getId_proveedor());

            int filas = ps.executeUpdate();
            System.out.println("Insertado correctamente (" + filas + " fila/s)");
            conn.close();
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
        }
    }

    public static void actualizarProducto(Producto producto){
        String sql =
                "UPDATE public.producto\n" +
                        "SET nombre_producto=?, id_categoria=?, cantidad_por_unidad=?, precio_unidad=?, unidades_en_existencia=?, unidades_en_pedido=?, nivel_nuevo_pedido=?, suspendido=?, id_proveedor=?\n" +
                        "WHERE id_producto=?;";
        try {
            Connection conn = Conexion.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);


            ps.setString(1, producto.getNombre_producto());
            ps.setInt(2,  producto.getId_categoria());
            ps.setString(3, producto.getCantidad_por_unidad());
            ps.setInt(4,  producto.getPrecio_unidad());
            ps.setInt(5,  producto.getUnidades_en_existencia());
            ps.setInt(6,  producto.getUnidades_en_pedido());
            ps.setInt(7,  producto.getNivel_nuevo_pedido());
            ps.setBoolean(8, producto.isSuspendido());
            ps.setInt(9, producto.getId_proveedor());

            ps.setInt(10,  producto.getId_producto());

            int filas = ps.executeUpdate();
            System.out.println("Producto actualizado (" + filas + " fila/s)");
            conn.close();
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    public static void eliminarProducto(int id){
        String sql =
                "DELETE FROM public.producto\n" +
                        "WHERE id_producto=?";
        try {
            Connection conn = Conexion.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            System.out.println("Producto eliminado (" + filas + " fila/s)");
            conn.close();
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}