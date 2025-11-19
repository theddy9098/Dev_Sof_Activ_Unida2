package Core.Port;

import Core.Domain.Aplicacion;

import java.util.List;
import java.util.Optional;

public interface AplicacionRepository {
    Aplicacion save(Aplicacion aplicacion);

    Optional<Aplicacion> findById(Long id);

    List<Aplicacion> findAll();

    Aplicacion update(Long id, Aplicacion aplicacion);

    void delete(Long id);
}
