package DataBase.cahe.repository;

import DataBase.cahe.dto.AplicacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AplicacionJpaRepository extends JpaRepository<AplicacionEntity, Long> {
}
