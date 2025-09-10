package org.example.resolValliV;

import org.example.resolValliV.ejercitacion.Empleado;
import org.example.resolValliV.ejercitacion.Producto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.println("¡Es la base de datos tutifruti!" +
                "\n¿Que le gustaria hacer?" +
                "\n1. Gestionar empleados" +
                "\n2. Gestionar productos");
        int opcionClases = scanner.nextInt();

        if (opcionClases==1){
            System.out.println( "Gestion de empleados "+
                    "\n1. Obtener lista de los empleados" +
                    "\n2. Obtener un empleado por ID" +
                    "\n3. Obtene el ultimo id de la tabla empleado" +
                    "\n4. Inserta un nuevo empleado." +
                    "\n5. Actualizar informacion de empleado" +
                    "\n6. Elimina informacion de empleado");
            int opcionMetodo = scanner.nextInt();
            switch (opcionMetodo){
                case 1:
                    System.out.println("Listado de empleados");
                    Empleado.obtenerEmpleados();
                    break;
                case 2:
                    System.out.println("Ingrese id del empleado");
                    int idemp = scanner.nextInt();
                    Empleado empleado = Empleado.obtenerEmpleado(idemp);

                    if (empleado != null) {
                        System.out.println(empleado);
                    } else {
                        System.out.println("No se encontro empleado con ID: " + idemp);
                    }
                    break;
                case 3:
                    System.out.println("El ultimo id ingresado es: " + Empleado.obtenerUltimoId());
                    break;
                case 4:
                    System.out.println("Ingrese datos del empleado");

                    System.out.print("ID: ");
                    int id_empleado = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = scanner.nextLine().trim();
                    scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine().trim();
                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine().trim();
                    System.out.print("Tratamiento (Sr./Sra./etc.): ");
                    String tratamiento = scanner.nextLine().trim();
                    LocalDate fechaNac = null;
                    while (fechaNac == null) {
                        System.out.print("Fecha de nacimiento (yyyy-MM-dd): ");
                        String fechaNacimiento = scanner.nextLine().trim();
                        try {
                            fechaNac = LocalDate.parse(fechaNacimiento, fmt);
                        } catch (DateTimeParseException e) {
                            System.out.println("Formato inválido, probá de nuevo.");
                        }
                    }

                    // Fecha de contratación con bucle de validación
                    LocalDate fechaCont = null;
                    while (fechaCont == null) {
                        System.out.print("Fecha de contratación (yyyy-MM-dd): ");
                        String fechaContrato = scanner.nextLine().trim();
                        try {
                            fechaCont = LocalDate.parse(fechaContrato, fmt);
                        } catch (DateTimeParseException e) {
                            System.out.println("Formato inválido, probá de nuevo.");
                        }
                    }
                    System.out.print("Dirección: ");
                    String direccion = scanner.nextLine().trim();
                    System.out.print("Teléfono domicilio: ");
                    String telefono = scanner.nextLine().trim();
                    System.out.print("Notas: ");
                    String notas = scanner.nextLine().trim();
                    System.out.println("ID Jefe: ");
                    int jefeId = scanner.nextInt();
                    System.out.println("ID Localidad: ");
                    int idLocalidad = scanner.nextInt();

                    Empleado emp = new Empleado(
                            id_empleado,
                            apellido,
                            nombre,
                            cargo,
                            tratamiento,
                            fechaNac,
                            fechaCont,
                            direccion,
                            telefono,
                            notas,
                            jefeId,
                            idLocalidad
                    );
                    //Carga de prueba
                    /*Empleado emp = new Empleado(
                            13,
                            "Pérez",
                            "Lucía",
                            "Vendedora",
                            "Sra.",
                            LocalDate.of(1995, 3, 12),
                            LocalDate.now(),
                            "Calle Falsa 123",
                            "3425555555",
                            "Nueva incorporación",
                            1,
                            131
                    );*/
                    // Insertar en la base
                    Empleado.agregarEmpleado(emp);
                    break;
                case 5:
                    System.out.print("Ingrese el ID del empleado a modificar: ");
                    id_empleado = scanner.nextInt();

                    Empleado e = Empleado.obtenerEmpleado(id_empleado);
                    if (e == null) {
                        System.out.println("No existe empleado con ID " + id_empleado);
                        return;
                    }
                    scanner.nextLine();
                    System.out.print("Apellido: ");
                    apellido = scanner.nextLine().trim();

                    System.out.print("Nombre: ");
                    nombre = scanner.nextLine().trim();

                    System.out.print("Cargo: ");
                    cargo = scanner.nextLine().trim();

                    System.out.print("Tratamiento (Sr./Sra./etc.): ");
                    tratamiento = scanner.nextLine().trim();

                    System.out.print("Fecha de nacimiento (yyyy-MM-dd): ");
                    fechaNac = LocalDate.parse(scanner.nextLine().trim(), fmt);

                    System.out.print("Fecha de contratación (yyyy-MM-dd): ");
                    fechaCont = LocalDate.parse(scanner.nextLine().trim(), fmt);

                    System.out.print("Dirección: ");
                    direccion = scanner.nextLine().trim();

                    System.out.print("Teléfono domicilio: ");
                    telefono = scanner.nextLine().trim();

                    System.out.print("Notas: ");
                    notas = scanner.nextLine().trim();

                    System.out.print("ID del jefe (número, 0 si no tiene): ");
                    jefeId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("ID de la localidad (número existente): ");
                    idLocalidad = scanner.nextInt();

                    Empleado nuevo = new Empleado(
                            id_empleado,
                            apellido,
                            nombre,
                            cargo,
                            tratamiento,
                            fechaNac,
                            fechaCont,
                            direccion,
                            telefono,
                            notas,
                            jefeId,
                            idLocalidad
                    );

                    // Insertar en la base
                    Empleado.actualizarEmpleado(nuevo);
                    System.out.println("Empleado cargado correctamente");

                    //Prueba
                    /*Empleado actualizado = new Empleado(
                            13,                        // id_empleado a actualizar
                            "Gómez",                   // apellido nuevo
                            "María",                   // nombre nuevo
                            "Supervisora",             // cargo
                            "Sra.",                    // tratamiento
                            LocalDate.of(1990, 5, 12), // fecha nacimiento
                            LocalDate.now(),           // fecha contratación
                            "Calle Actualizada 456",   // dirección
                            "3424449999",              // teléfono
                            "Notas modificadas",       // notas
                            1,                         // jefe (id_empleado de su jefe)
                            2                          // id_localidad existente
                    );*/
                    break;
                case 6:
                    System.out.println("Ingrese id del empleado que desea eliminar");
                    int id_emp = scanner.nextInt();
                    Empleado.eliminarEmpleado(id_emp);
                    break;
                default:
                    System.out.println(" Opcion no valida, intentelo de nuevo");
                    main(args);
                    break;
            }
        }else if (opcionClases==2){
            System.out.println( "Gestion de productos "+
                    "\n1. Obtener lista de los productos" +
                    "\n2. Obtener un producto por ID" +
                    "\n3. Obtene el ultimo id de la tabla producto" +
                    "\n4. Inserta un nuevo producto." +
                    "\n5. Actualizar informacion de producto" +
                    "\n6. Elimina informacion de producto");
            int opcionMetodo = scanner.nextInt();
            switch (opcionMetodo){
                case 1:
                    System.out.println("Listado de productos");
                    Producto.obtenerProductos();
                    break;
                case 2:
                    System.out.println("Ingrese id del producto");
                    int idproducto = scanner.nextInt();
                    Producto producto = Producto.obtenerProducto(idproducto);

                    if (producto != null) {
                        System.out.println(producto);
                    } else {
                        System.out.println("No se encontro producto con ID: " + idproducto);
                    }
                    break;
                case 3:
                    System.out.println("El ultimo id ingresado es: " + Producto.obtenerUltimoId());
                    break;
                case 4:
                    System.out.print("ID: ");
                    int id_producto = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Nombre: ");
                    String nombre_producto = scanner.nextLine().trim();

                    System.out.print("Categoria: ");
                    int id_categoria = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Cantidad por unidad: ");
                    String cantidad_por_unidad = scanner.nextLine().trim();

                    System.out.print("Precio unidad: ");
                    int precio_unidad = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Unidades en existencia: ");
                    int unidades_en_existencia = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Unidades en pedido: ");
                    int unidades_en_pedido = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Nivel nuevo pedido: ");
                    int nivel_nuevo_pedido = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Suspendido (true/false): ");
                    boolean suspendido = scanner.nextBoolean(); scanner.nextLine(); // NO uses hasNextBoolean()

                    System.out.print("ID proveedor: ");
                    int id_proveedor = scanner.nextInt(); scanner.nextLine();

                    Producto prod = new Producto(
                            id_producto,
                            nombre_producto,
                            id_categoria,
                            cantidad_por_unidad,
                            precio_unidad,
                            unidades_en_existencia,
                            unidades_en_pedido,
                            nivel_nuevo_pedido,
                            suspendido,
                            id_proveedor

                    );
                    Producto.agregarProducto(prod);
                    break;
                case 5:
                    System.out.print("Ingrese el ID del producto a modificar: ");
                    id_producto = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nuevo nombre: ");
                    nombre_producto = scanner.nextLine().trim();

                    System.out.print("Nueva categoría: ");
                    id_categoria = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Nueva cantidad por unidad: ");
                    cantidad_por_unidad = scanner.nextLine().trim();

                    System.out.print("Nuevo precio unidad: ");
                    precio_unidad = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Nuevas unidades en existencia: ");
                    unidades_en_existencia = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Nuevas unidades en pedido: ");
                    unidades_en_pedido = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Nuevo nivel de pedido: ");
                    nivel_nuevo_pedido = scanner.nextInt(); scanner.nextLine();

                    System.out.print("Suspendido (true/false): ");
                    suspendido = scanner.nextBoolean(); scanner.nextLine();

                    System.out.print("Nuevo ID de proveedor: ");
                    id_proveedor = scanner.nextInt(); scanner.nextLine();
                    prod = new Producto(
                            id_producto,
                            nombre_producto,
                            id_categoria,
                            cantidad_por_unidad,
                            precio_unidad,
                            unidades_en_existencia,
                            unidades_en_pedido,
                            nivel_nuevo_pedido,
                            suspendido,
                            id_proveedor
                    );
                    Producto.actualizarProducto(prod);

                    break;
                case 6:
                    System.out.println("Ingrese id del producto que desea eliminar");
                    id_producto = scanner.nextInt();
                    Producto.eliminarProducto(id_producto);
                    break;
                default:
                    System.out.println(" Opcion no valida, intentelo de nuevo");
                    main(args);
                    break;
            }
        }else{
            System.out.println("Numero incorrecto, intentelo de nuevo");
            main(args);
        }
    }
}
