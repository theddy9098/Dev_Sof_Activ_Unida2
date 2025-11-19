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
    public CommandLineRunner testAplicacion(AplicacionService service) {
        return args -> {
            System.out.println("\n=== INICIANDO PRUEBAS DE LA APLICACIÓN ===\n");

            // 1. CREAR una aplicación
            System.out.println("  CREANDO una nueva aplicación...");
            Aplicacion app1 = new Aplicacion(
                    null,
                    "Visort",
                    "Microsoft",
                    "Editor de código",
                    "TypeScript",
                    "JavaScript",
                    "No",
                    "Si",
                    64,
                    "Windows, Linux, macOS",
                    "2GB RAM, 500MB disco",
                    "MIT",
                    0.0,
                    "Editor de código ligero y potente",
                    "https://code.visualstudio.com",
                    "support@microsoft.com",
                    250.5
            );

            Aplicacion guardada1 = service.crear(app1);
            System.out.println(" Aplicación creada con ID: " + guardada1.getId());
            System.out.println("   Nombre: " + guardada1.getNombre() + "\n");

            // 2. CREAR otra aplicación
            System.out.println(" CREANDO otra aplicación...");
            Aplicacion app2 = new Aplicacion(
                    null,
                    "Nueva App",
                    "JetBrains",
                    "IDE Java",
                    "Java",
                    "Kotlin",
                    "Si",
                    "Si",
                    64,
                    "Windows, Linux, macOS",
                    "4GB RAM, 2GB disco",
                    "Comercial",
                    199.99,
                    "IDE profesional para Java y Kotlin",
                    "https://www.jetbrains.com/idea",
                    "sales@jetbrains.com",
                    750.0
            );

            Aplicacion guardada2 = service.crear(app2);
            System.out.println(" Aplicación creada con ID: " + guardada2.getId());
            System.out.println("   Nombre: " + guardada2.getNombre() + "\n");

            // 3. LISTAR todas las aplicaciones
            System.out.println("  LISTANDO todas las aplicaciones...");
            var aplicaciones = service.listar();
            System.out.println(" Total de aplicaciones: " + aplicaciones.size());
            aplicaciones.forEach(app ->
                    System.out.println("   - ID: " + app.getId() + " | Nombre: " + app.getNombre() + " | Proveedor: " + app.getProveedor())
            );
            System.out.println();

            // 4. BUSCAR una aplicación por ID
            if (!aplicaciones.isEmpty()) {
                Long idBuscar = aplicaciones.get(0).getId();
                System.out.println("  BUSCANDO aplicación con ID: " + idBuscar);
                Aplicacion encontrada = service.buscarPorId(idBuscar);
                if (encontrada != null) {
                    System.out.println("   Aplicación encontrada:");
                    System.out.println("   Nombre: " + encontrada.getNombre());
                    System.out.println("   Proveedor: " + encontrada.getProveedor());
                    System.out.println("   Precio: $" + encontrada.getPrecio());
                    System.out.println("   Descripción: " + encontrada.getDescripcion() + "\n");
                }
            }

            // 5. ACTUALIZAR una aplicación
            if (!aplicaciones.isEmpty()) {
                Long idActualizar = aplicaciones.get(0).getId();
                System.out.println("  ACTUALIZANDO aplicación con ID: " + idActualizar);
                Aplicacion appActualizar = service.buscarPorId(idActualizar);
                appActualizar.setPrecio(49.99);
                appActualizar.setDescripcion("Editor actualizado con nuevas características");

                Aplicacion actualizada = service.actualizar(idActualizar, appActualizar);
                System.out.println(" Aplicación actualizada:");
                System.out.println("   Nombre: " + actualizada.getNombre());
                System.out.println("   Nuevo precio: $" + actualizada.getPrecio());
                System.out.println("   Nueva descripción: " + actualizada.getDescripcion() + "\n");
            }

            // 6. LISTAR nuevamente después de actualizar
            System.out.println("6  LISTANDO aplicaciones después de actualizar...");
            var aplicacionesActualizadas = service.listar();
            System.out.println(" Total de aplicaciones: " + aplicacionesActualizadas.size());
            aplicacionesActualizadas.forEach(app ->
                    System.out.println("   - ID: " + app.getId() + " | Nombre: " + app.getNombre() + " | Precio: $" + app.getPrecio())
            );
            System.out.println();

            // 7. ELIMINAR una aplicación (opcional - comentado para preservar datos)
            if (aplicacionesActualizadas.size() > 1) {
                Long idEliminar = aplicacionesActualizadas.get(aplicacionesActualizadas.size() - 1).getId();
                System.out.println(" ELIMINANDO aplicación con ID: " + idEliminar);
                service.eliminar(idEliminar);
                System.out.println(" Aplicación eliminada correctamente\n");
            }

            // 8. LISTAR final
            System.out.println("  LISTADO FINAL de aplicaciones...");
            var aplicacionesFinal = service.listar();
            System.out.println(" Total de aplicaciones finales: " + aplicacionesFinal.size());
            aplicacionesFinal.forEach(app ->
                    System.out.println("   - ID: " + app.getId() + " | Nombre: " + app.getNombre())
            );

            System.out.println("\n=== PRUEBAS COMPLETADAS EXITOSAMENTE ===\n");
            System.out.println(" La aplicación está lista en: http://localhost:8080/api");
            System.out.println(" Documentación: http://localhost:8080/api/swagger-ui.html\n");
        };
    }
}