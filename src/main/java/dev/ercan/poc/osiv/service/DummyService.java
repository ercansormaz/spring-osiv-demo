package dev.ercan.poc.osiv.service;

import dev.ercan.poc.osiv.entity.DummyChildEntity;
import dev.ercan.poc.osiv.entity.DummyEntity;
import dev.ercan.poc.osiv.repository.DummyChildEntityRepository;
import dev.ercan.poc.osiv.repository.DummyEntityRepository;
import jakarta.annotation.PostConstruct;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DummyService {

  private final DummyEntityRepository dummyEntityRepository;
  private final DummyChildEntityRepository dummyChildEntityRepository;

  @PostConstruct
  public void initData() {
    for (long i = 1; i <= 10; i++) {
      DummyEntity parent = new DummyEntity();
      parent.setName("Parent " + i);
      dummyEntityRepository.save(parent);


      for (long j = 1; j <= 5; j++) {
        DummyChildEntity child = new DummyChildEntity();
        child.setName("Child " + j + " of Parent " + i);
        child.setParent(parent);
        dummyChildEntityRepository.save(child);
      }
    }
  }

  public List<DummyEntity> getAllWithChildren() {
    // Works fine even when OSIV is false
    return dummyEntityRepository.findAllWithChildren();
  }

  public List<DummyEntity> getAllWithoutChildren() {
    // Returns parents but children remain uninitialized
    return dummyEntityRepository.findAll();
  }

}
