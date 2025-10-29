package dev.ercan.poc.osiv.controller;

import dev.ercan.poc.osiv.entity.DummyEntity;
import dev.ercan.poc.osiv.service.DummyService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DummyController {

  private final DummyService dummyService;

  @GetMapping("/lazy")
  public List<DummyEntity> lazyFail() {
    // Will throw LazyInitializationException if OSIV=false
    List<DummyEntity> parents = dummyService.getAllWithoutChildren();
    // Trigger lazy loading
    parents.forEach(p -> p.setChildCount(p.getChildren().size()));
    return parents;
  }

  @GetMapping("/entity-graph")
  public List<DummyEntity> safeFetch() {
    // Uses @EntityGraph to load children
    List<DummyEntity> parents = dummyService.getAllWithChildren();
    parents.forEach(p -> p.setChildCount(p.getChildren().size()));
    return parents;
  }

}
