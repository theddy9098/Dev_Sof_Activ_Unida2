package Service.Add;

import Core.Domain.Aplicacion;
import Core.Port.AplicacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AplicacionService {
    private final AplicacionRepository repository;

    public AplicacionService(AplicacionRepository repository) {
        this.repository = repository;
    }

    public Aplicacion crear(Aplicacion aplicacion) {
        return repository.save(aplicacion);
    }

    public List<Aplicacion> listar() {
        return repository.findAll();
    }

    public Aplicacion buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Aplicacion actualizar(Long id, Aplicacion aplicacion) {
        return repository.update(id, aplicacion);
    }

    public void eliminar(Long id) {
        repository.delete(id);
    }
}
