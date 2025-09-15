package co.com.gym.jpa;

import co.com.gym.jpa.entity.MiembroEntity;
import co.com.gym.jpa.helper.AdapterOperations;
import co.com.gym.model.miembro.Miembro;
import co.com.gym.model.miembro.gateways.MiembroRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JPARepositoryAdapter extends AdapterOperations<Miembro, MiembroEntity, String, JPARepository>
    implements MiembroRepository
{

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, Miembro.class/* change for domain model */));
    }
}
