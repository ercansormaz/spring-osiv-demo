package dev.ercan.poc.osiv.repository;

import dev.ercan.poc.osiv.entity.DummyEntity;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DummyEntityRepository extends JpaRepository<DummyEntity, Long> {

  @EntityGraph(attributePaths = "children")
  @Query("SELECT d FROM DummyEntity d")
  List<DummyEntity> findAllWithChildren();

}
