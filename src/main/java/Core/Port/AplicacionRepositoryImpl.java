package Core.Port;

import Core.Domain.Aplicacion;
import DataBase.cahe.dto.AplicacionEntity;
import DataBase.cahe.mappers.AplicacionEntityMapper;
import DataBase.cahe.repository.AplicacionJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class AplicacionRepositoryImpl implements AplicacionRepository {

    private final AplicacionJpaRepository jpaRepository;
    private final AplicacionEntityMapper mapper;

    public AplicacionRepositoryImpl(AplicacionJpaRepository jpaRepository, AplicacionEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Aplicacion save(Aplicacion aplicacion) {
        AplicacionEntity entity = mapper.toEntity(aplicacion);
        AplicacionEntity guardada = jpaRepository.save(entity);
        return mapper.toDomain(guardada);
    }

    @Override
    public Optional<Aplicacion> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Aplicacion> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Aplicacion update(Long id, Aplicacion aplicacion) {
        if (!jpaRepository.existsById(id)) {
            throw new RuntimeException("Aplicación no encontrada con id: " + id);
        }
        AplicacionEntity entity = mapper.toEntity(aplicacion);
        entity.setId(id);
        AplicacionEntity actualizada = jpaRepository.save(entity);
        return mapper.toDomain(actualizada);
    }

    @Override
    public void delete(Long id) {
        if (!jpaRepository.existsById(id)) {
            throw new RuntimeException("No existe aplicación con id: " + id);
        }
        jpaRepository.deleteById(id);
    }
}
