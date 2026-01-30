package net.yallerco.redis.persistence.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import net.yallerco.redis.persistence.entity.Pais;

public interface PaisRepository extends JpaRepository<Pais, Long>{

}
