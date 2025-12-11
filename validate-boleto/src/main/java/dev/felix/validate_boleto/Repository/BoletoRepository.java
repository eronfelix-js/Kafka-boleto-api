package dev.felix.validate_boleto.Repository;

import dev.felix.validate_boleto.Entity.BoletoEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoletoRepository extends CrudRepository<BoletoEntity , Integer> {

    BoletoEntity findByCodigoBarras(String codigoBarras);

}
