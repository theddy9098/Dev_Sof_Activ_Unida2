package Core.Domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Aplicacion {
    private Long id;
    private String nombre;
    private String proveedor;
    private String categoria;
    private String lenguajePrincipal;
    private String lenguajeSecundario;
    private String usaBd;
    private String requiereConexionRed;
    private int numBits;
    private String sistemaOperativo;
    private String requisitosHardware;
    private String licencia;
    private double precio;
    private String descripcion;
    private String web;
    private String correo;
    private double tamanoInstalador;
}
