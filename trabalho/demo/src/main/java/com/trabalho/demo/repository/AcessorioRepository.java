package com.trabalho.demo.repository;

import com.trabalho.demo.entity.AcessorioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcessorioRepository extends JpaRepository<AcessorioEntity, Long> {

}
