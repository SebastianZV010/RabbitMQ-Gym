package co.com.gym.jpa;

import co.com.gym.jpa.entity.MiembroEntity;
import co.com.gym.model.miembro.Miembro;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

    public interface JPARepository extends CrudRepository<MiembroEntity, String>, QueryByExampleExecutor<MiembroEntity> {
}
