package Rest.mappers;

import Core.Domain.Aplicacion;
import Rest.Dto.AplicacionDto;
import org.springframework.stereotype.Component;

@Component

public class AplicacionMapper {
    
    public Aplicacion toDomain(AplicacionDto dto) {
        return new Aplicacion(
                null,
                dto.getNombre(),
                dto.getProveedor(),
                dto.getCategoria(),
                dto.getLenguajePrincipal(),
                dto.getLenguajeSecundario(),
                dto.getUsaBd(),
                dto.getRequiereConexionRed(),
                dto.getNumBits(),
                dto.getSistemaOperativo(),
                dto.getRequisitosHardware(),
                dto.getLicencia(),
                dto.getPrecio(),
                dto.getDescripcion(),
                dto.getWeb(),
                dto.getCorreo(),
                dto.getTamanoInstalador()
        );
    }

    public AplicacionDto toDto(Aplicacion aplicacion) {
        AplicacionDto dto = new AplicacionDto();
        dto.setId(aplicacion.getId());
        dto.setNombre(aplicacion.getNombre());
        dto.setProveedor(aplicacion.getProveedor());
        dto.setCategoria(aplicacion.getCategoria());
        dto.setLenguajePrincipal(aplicacion.getLenguajePrincipal());
        dto.setLenguajeSecundario(aplicacion.getLenguajeSecundario());
        dto.setUsaBd(aplicacion.getUsaBd());
        dto.setRequiereConexionRed(aplicacion.getRequiereConexionRed());
        dto.setNumBits(aplicacion.getNumBits());
        dto.setSistemaOperativo(aplicacion.getSistemaOperativo());
        dto.setRequisitosHardware(aplicacion.getRequisitosHardware());
        dto.setLicencia(aplicacion.getLicencia());
        dto.setPrecio(aplicacion.getPrecio());
        dto.setDescripcion(aplicacion.getDescripcion());
        dto.setWeb(aplicacion.getWeb());
        dto.setCorreo(aplicacion.getCorreo());
        dto.setTamanoInstalador(aplicacion.getTamanoInstalador());
        return dto;
    }
}
