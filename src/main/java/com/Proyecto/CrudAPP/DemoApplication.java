package com.Proyecto.CrudAPP;

import Core.Domain.Aplicacion;
import Service.Add.AplicacionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "DataBase.cahe.repository")
@EntityScan(basePackages = "DataBase.cahe.dto")
@ComponentScan(basePackages = {
        "com.Proyecto.CrudAPP",
        "Core.Port",
        "DataBase.cahe.mappers",
        "Rest",
        "Service"
})
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner menuInteractivo(AplicacionService service) {
        return args -> {
            Scanner scanner = new Scanner(System.in);
            boolean continuar = true;

            System.out.println("\nSISTEMA DE GESTION DE APLICACIONES\n");

            while (continuar) {
                mostrarMenu();

                try {
                    int opcion = Integer.parseInt(scanner.nextLine());

                    switch (opcion) {
                        case 1 -> crearAplicacion(scanner, service);
                        case 2 -> listarAplicaciones(service);
                        case 3 -> buscarPorId(scanner, service);
                        case 4 -> actualizarAplicacion(scanner, service);
                        case 5 -> eliminarAplicacion(scanner, service);
                        case 0 -> {
                            continuar = false;
                            System.out.println("\nGracias por usar el sistema.\n");
                        }
                        default -> System.out.println("\nOpcion invalida.\n");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("\nIngrese un numero valido.\n");
                } catch (Exception e) {
                    System.out.println("\nError: " + e.getMessage() + "\n");
                }
            }

            scanner.close();
        };
    }

    private void mostrarMenu() {
        System.out.println("MENU PRINCIPAL");
        System.out.println("1. Crear nueva aplicacion");
        System.out.println("2. Listar todas las aplicaciones");
        System.out.println("3. Buscar aplicacion por ID");
        System.out.println("4. Actualizar aplicacion");
        System.out.println("5. Eliminar aplicacion");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private void crearAplicacion(Scanner scanner, AplicacionService service) {
        System.out.println("\nCREAR NUEVA APLICACION\n");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Proveedor: ");
        String proveedor = scanner.nextLine();

        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();

        System.out.print("Lenguaje Principal: ");
        String lenguajePrincipal = scanner.nextLine();

        System.out.print("Lenguaje Secundario: ");
        String lenguajeSecundario = scanner.nextLine();

        System.out.print("Usa Base de Datos (Si/No): ");
        String usaBd = scanner.nextLine();

        System.out.print("Requiere Conexion de Red (Si/No): ");
        String requiereConexionRed = scanner.nextLine();

        System.out.print("Numero de Bits (32/64): ");
        int numBits = Integer.parseInt(scanner.nextLine());

        System.out.print("Sistema Operativo: ");
        String sistemaOperativo = scanner.nextLine();

        System.out.print("Requisitos de Hardware: ");
        String requisitosHardware = scanner.nextLine();

        System.out.print("Licencia: ");
        String licencia = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = Double.parseDouble(scanner.nextLine());

        System.out.print("Descripcion: ");
        String descripcion = scanner.nextLine();

        System.out.print("Sitio Web: ");
        String web = scanner.nextLine();

        System.out.print("Correo de Contacto: ");
        String correo = scanner.nextLine();

        System.out.print("Tamano del Instalador (MB): ");
        double tamanoInstalador = Double.parseDouble(scanner.nextLine());

        Aplicacion nuevaApp = new Aplicacion(
                null,
                nombre,
                proveedor,
                categoria,
                lenguajePrincipal,
                lenguajeSecundario,
                usaBd,
                requiereConexionRed,
                numBits,
                sistemaOperativo,
                requisitosHardware,
                licencia,
                precio,
                descripcion,
                web,
                correo,
                tamanoInstalador
        );

        Aplicacion guardada = service.crear(nuevaApp);
        System.out.println("\nAplicacion creada exitosamente con ID: " + guardada.getId() + "\n");
    }

    private void listarAplicaciones(AplicacionService service) {
        System.out.println("\nLISTADO DE APLICACIONES\n");

        List<Aplicacion> aplicaciones = service.listar();

        if (aplicaciones.isEmpty()) {
            System.out.println("No hay aplicaciones registradas.\n");
        } else {
            System.out.println("Total de aplicaciones: " + aplicaciones.size() + "\n");

            for (Aplicacion app : aplicaciones) {
                System.out.println("ID: " + app.getId() +
                        " | Nombre: " + app.getNombre() +
                        " | Proveedor: " + app.getProveedor() +
                        " | Precio: $" + app.getPrecio());
            }
            System.out.println();
        }
    }

    private void buscarPorId(Scanner scanner, AplicacionService service) {
        System.out.println("\nBUSCAR APLICACION POR ID\n");

        System.out.print("Ingrese el ID de la aplicacion: ");
        Long id = Long.parseLong(scanner.nextLine());

        try {
            Aplicacion app = service.buscarPorId(id);
            System.out.println("\nAplicacion encontrada:\n");
            mostrarDetallesAplicacion(app);
        } catch (Exception e) {
            System.out.println("\nNo se encontro ninguna aplicacion con ID: " + id + "\n");
        }
    }

    private void actualizarAplicacion(Scanner scanner, AplicacionService service) {
        System.out.println("\nACTUALIZAR APLICACION\n");

        System.out.print("Ingrese el ID de la aplicacion a actualizar: ");
        Long id = Long.parseLong(scanner.nextLine());

        try {
            Aplicacion app = service.buscarPorId(id);
            System.out.println("\nAplicacion actual:");
            mostrarDetallesAplicacion(app);

            System.out.println("\nIngrese los nuevos datos (presione Enter para mantener el valor actual):\n");

            System.out.print("Nombre [" + app.getNombre() + "]: ");
            String nombre = scanner.nextLine();
            if (!nombre.isEmpty()) app.setNombre(nombre);

            System.out.print("Proveedor [" + app.getProveedor() + "]: ");
            String proveedor = scanner.nextLine();
            if (!proveedor.isEmpty()) app.setProveedor(proveedor);

            System.out.print("Categoria [" + app.getCategoria() + "]: ");
            String categoria = scanner.nextLine();
            if (!categoria.isEmpty()) app.setCategoria(categoria);

            System.out.print("Precio [" + app.getPrecio() + "]: ");
            String precioStr = scanner.nextLine();
            if (!precioStr.isEmpty()) app.setPrecio(Double.parseDouble(precioStr));

            System.out.print("Descripcion [" + app.getDescripcion() + "]: ");
            String descripcion = scanner.nextLine();
            if (!descripcion.isEmpty()) app.setDescripcion(descripcion);

            Aplicacion actualizada = service.actualizar(id, app);
            System.out.println("\nAplicacion actualizada exitosamente!\n");
            mostrarDetallesAplicacion(actualizada);
        } catch (Exception e) {
            System.out.println("\nError al actualizar: " + e.getMessage() + "\n");
        }
    }

    private void eliminarAplicacion(Scanner scanner, AplicacionService service) {
        System.out.println("\nELIMINAR APLICACION\n");

        System.out.print("Ingrese el ID de la aplicacion a eliminar: ");
        Long id = Long.parseLong(scanner.nextLine());

        try {
            Aplicacion app = service.buscarPorId(id);
            System.out.println("\nAplicacion a eliminar:");
            System.out.println("ID: " + app.getId());
            System.out.println("Nombre: " + app.getNombre());
            System.out.println("Proveedor: " + app.getProveedor());

            System.out.print("\nEsta seguro de que desea eliminar esta aplicacion? (Si/No): ");
            String confirmacion = scanner.nextLine();

            if (confirmacion.equalsIgnoreCase("Si") || confirmacion.equalsIgnoreCase("S")) {
                service.eliminar(id);
                System.out.println("\nAplicacion eliminada exitosamente!\n");
            } else {
                System.out.println("\nOperacion cancelada.\n");
            }
        } catch (Exception e) {
            System.out.println("\nError: No se encontro la aplicacion con ID: " + id + "\n");
        }
    }

    private void mostrarDetallesAplicacion(Aplicacion app) {
        System.out.println("ID: " + app.getId());
        System.out.println("Nombre: " + app.getNombre());
        System.out.println("Proveedor: " + app.getProveedor());
        System.out.println("Categoria: " + app.getCategoria());
        System.out.println("Lenguaje Principal: " + app.getLenguajePrincipal());
        System.out.println("Lenguaje Secundario: " + app.getLenguajeSecundario());
        System.out.println("Usa BD: " + app.getUsaBd());
        System.out.println("Requiere Red: " + app.getRequiereConexionRed());
        System.out.println("Bits: " + app.getNumBits());
        System.out.println("Sistema Operativo: " + app.getSistemaOperativo());
        System.out.println("Requisitos Hardware: " + app.getRequisitosHardware());
        System.out.println("Licencia: " + app.getLicencia());
        System.out.println("Precio: $" + app.getPrecio());
        System.out.println("Descripcion: " + app.getDescripcion());
        System.out.println("Web: " + app.getWeb());
        System.out.println("Correo: " + app.getCorreo());
        System.out.println("Tamano Instalador: " + app.getTamanoInstalador() + " MB");
        System.out.println();
    }
}