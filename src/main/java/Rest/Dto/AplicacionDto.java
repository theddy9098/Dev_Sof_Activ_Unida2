package Rest.Dto;

import lombok.Data;

@Data
public class AplicacionDto {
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
    private double  precio;
    private String descripcion;
    private String web;
    private String correo;
    private double tamanoInstalador;
}
