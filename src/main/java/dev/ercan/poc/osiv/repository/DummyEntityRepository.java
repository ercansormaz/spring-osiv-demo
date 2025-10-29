package dev.ercan.poc.osiv.repository;

import dev.ercan.poc.osiv.entity.DummyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DummyEntityRepository extends JpaRepository<DummyEntity, Long> {

}
