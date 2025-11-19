package DataBase.cahe.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "aplicaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AplicacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @Column(length = 2000)
    private String descripcion;

    private String web;
    private String correo;
    private double tamanoInstalador;
}
