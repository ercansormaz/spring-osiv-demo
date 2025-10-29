package dev.ercan.poc.osiv.controller;

import dev.ercan.poc.osiv.entity.DummyEntity;
import dev.ercan.poc.osiv.service.DummyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DummyController {

  private final DummyService dummyService;

  @GetMapping("/short")
  public DummyEntity shortRequest() {
    return dummyService.getShortResponse();
  }

  @GetMapping("/long")
  public DummyEntity longRequest() {
    return dummyService.getLongResponse();
  }

}
