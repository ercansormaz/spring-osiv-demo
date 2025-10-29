package dev.ercan.poc.osiv.service;

import dev.ercan.poc.osiv.entity.DummyEntity;
import dev.ercan.poc.osiv.repository.DummyEntityRepository;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Random;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DummyService {

  private final DummyEntityRepository dummyEntityRepository;

  private final Random random = new SecureRandom();

  public DummyEntity getShortResponse() {
    return dummyEntityRepository.findById(random.nextLong()).orElse(null);
  }


  public DummyEntity getLongResponse() {
    DummyEntity entity = dummyEntityRepository.findById(random.nextLong()).orElse(null);

    try {
      // simulate long processing as IO
      Thread.sleep(Duration.ofSeconds(5));
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }

    return entity;
  }

}
