package dev.ercan.poc.osiv.repository;

import dev.ercan.poc.osiv.entity.DummyChildEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DummyChildEntityRepository extends JpaRepository<DummyChildEntity, Long> {

}
