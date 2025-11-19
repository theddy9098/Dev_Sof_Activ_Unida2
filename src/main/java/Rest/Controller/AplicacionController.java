package Rest.Controller;

import Core.Domain.Aplicacion;
import Rest.Dto.AplicacionDto;
import Rest.mappers.AplicacionMapper;
import Service.Add.AplicacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aplicaciones")
public class AplicacionController {
    private final AplicacionService service;
    private final AplicacionMapper mapper;

    public AplicacionController(AplicacionService service, AplicacionMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public AplicacionDto crear(@RequestBody AplicacionDto dto) {
        Aplicacion app = mapper.toDomain(dto);
        Aplicacion guardada = service.crear(app);
        return mapper.toDto(guardada);
    }

    @GetMapping
    public List<AplicacionDto> listar() {
        return service.listar()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public AplicacionDto buscar(@PathVariable Long id) {
        return mapper.toDto(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public AplicacionDto actualizar(
            @PathVariable Long id,
            @RequestBody AplicacionDto dto
    ) {
        Aplicacion actualizada = service.actualizar(id, mapper.toDomain(dto));
        return mapper.toDto(actualizada);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Aplicación eliminada: " + id;
    }
}
