package com.minsait.asistencia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.minsait.asistencia.model.TipoRegistroEntity;

@Repository
public interface ITipoRegistroRepository extends JpaRepository<TipoRegistroEntity, Long> {

}
