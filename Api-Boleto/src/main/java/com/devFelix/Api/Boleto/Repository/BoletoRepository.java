package com.devFelix.Api.Boleto.Repository;

import com.devFelix.Api.Boleto.Entity.BoletoEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BoletoRepository extends CrudRepository<BoletoEntity, Integer> {

    Optional<BoletoEntity> findByCodigoBarras(String codigoBarras);
}
