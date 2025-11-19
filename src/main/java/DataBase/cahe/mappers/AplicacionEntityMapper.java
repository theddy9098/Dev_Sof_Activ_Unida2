package DataBase.cahe.mappers;

import Core.Domain.Aplicacion;
import DataBase.cahe.dto.AplicacionEntity;
import org.springframework.stereotype.Component;

@Component
public class AplicacionEntityMapper {
   
    public Aplicacion toDomain(AplicacionEntity entity) {
        if (entity == null) return null;

        return new Aplicacion(
                entity.getId(),
                entity.getNombre(),
                entity.getProveedor(),
                entity.getCategoria(),
                entity.getLenguajePrincipal(),
                entity.getLenguajeSecundario(),
                entity.getUsaBd(),
                entity.getRequiereConexionRed(),
                entity.getNumBits(),
                entity.getSistemaOperativo(),
                entity.getRequisitosHardware(),
                entity.getLicencia(),
                entity.getPrecio(),
                entity.getDescripcion(),
                entity.getWeb(),
                entity.getCorreo(),
                entity.getTamanoInstalador()
        );
    }

    public AplicacionEntity toEntity(Aplicacion aplicacion) {
        if (aplicacion == null) return null;

        return new AplicacionEntity(
                aplicacion.getId(),
                aplicacion.getNombre(),
                aplicacion.getProveedor(),
                aplicacion.getCategoria(),
                aplicacion.getLenguajePrincipal(),
                aplicacion.getLenguajeSecundario(),
                aplicacion.getUsaBd(),
                aplicacion.getRequiereConexionRed(),
                aplicacion.getNumBits(),
                aplicacion.getSistemaOperativo(),
                aplicacion.getRequisitosHardware(),
                aplicacion.getLicencia(),
                aplicacion.getPrecio(),
                aplicacion.getDescripcion(),
                aplicacion.getWeb(),
                aplicacion.getCorreo(),
                aplicacion.getTamanoInstalador()
        );
    }
}
