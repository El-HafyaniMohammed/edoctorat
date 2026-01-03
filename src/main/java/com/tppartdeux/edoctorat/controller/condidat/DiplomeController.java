package com.tppartdeux.edoctorat.controller.condidat;

import com.tppartdeux.edoctorat.dto.candidat.DiplomeResponse;
import com.tppartdeux.edoctorat.service.DtoMapperService;
import com.tppartdeux.edoctorat.service.candidat.DiplomeService;
import com.tppartdeux.edoctorat.model.candidat.Diplome;
import com.tppartdeux.edoctorat.service.candidat.CandidatService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/candidat/diplomes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DiplomeController {

  private final DiplomeService diplomeService;
  private final CandidatService candidatService;
  private final DtoMapperService dtoMapperService;

  // CRUD Functions
  // Ajouter une diplome
  @PostMapping
  public ResponseEntity<DiplomeResponse> create(@RequestBody Diplome diplome) {
    Diplome created = diplomeService.create(diplome);
    DiplomeResponse response = dtoMapperService.toDiplomeResponse(created, null);
    return new ResponseEntity<>(response, HttpStatus.CREATED);

  }

  // Read All
  @GetMapping
  
  public ResponseEntity<List<DiplomeResponse>> findAllDip() {
    List<Diplome> diplomes = diplomeService.findAll();
    List<DiplomeResponse> responses = diplomes.stream()
        .map(d -> dtoMapperService.toDiplomeResponse(d, null))
        .collect(Collectors.toList());
    return ResponseEntity.ok(responses);

  }

  // Read By ID
  @GetMapping("/{id}")
  public ResponseEntity<DiplomeResponse> findById(@PathVariable Long id) {
    return diplomeService.findById(id)
        .map(diplome -> ResponseEntity.ok(dtoMapperService.toDiplomeResponse(diplome, null)))
        .orElse(ResponseEntity.notFound().build());
  }

  // Read By Candidat
  

  public ResponseEntity<List<DiplomeResponse>> findByCandidat(@PathVariable Long candidatId) {
    return candidatService.findById(candidatId)
        .map(candidat -> {
          List<Diplome> diplomes = diplomeService.findByCandidat(candidat);
          List<DiplomeResponse> responses = diplomes.stream()
              .map(d -> dtoMapperService.toDiplomeResponse(d, null))
              .collect(Collectors.toList());
          return ResponseEntity.ok(responses);
        })

        .orElse(ResponseEntity.notFound().build());
  }

  // Read By Type
  

  public ResponseEntity<List<DiplomeResponse>> findByType(@PathVariable String type) {
    List<Diplome> diplomes = diplomeService.findByType(type);
    List<DiplomeResponse> responses = diplomes.stream()
        .map(d -> dtoMapperService.toDiplomeResponse(d, null))
        .collect(Collectors.toList());
    return ResponseEntity.ok(responses);

  }

  // Read By Pays
  

  public ResponseEntity<List<DiplomeResponse>> findByPays(@PathVariable String pays) {
    List<Diplome> diplomes = diplomeService.findByPays(pays);
    List<DiplomeResponse> responses = diplomes.stream()
        .map(d -> dtoMapperService.toDiplomeResponse(d, null))
        .collect(Collectors.toList());
    return ResponseEntity.ok(responses);

  }

  // Update
  

  public ResponseEntity<DiplomeResponse> update(@PathVariable Long id, @RequestBody Diplome diplome) {
    try {
      Diplome updated = diplomeService.update(id, diplome);
      DiplomeResponse response = dtoMapperService.toDiplomeResponse(updated, null);
      return ResponseEntity.ok(response);
    } catch (RuntimeException e) {
      return ResponseEntity.notFound().build();
    }
  }

  // Delete
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    try {
      diplomeService.delete(id);
      return ResponseEntity.noContent().build();
    } catch (RuntimeException e) {
      return ResponseEntity.notFound().build();
    }
  }

  // Delete All
  @DeleteMapping
  public ResponseEntity<Void> deleteAll() {
    diplomeService.deleteAll();
    return ResponseEntity.noContent().build();
  }

  // Count
  @GetMapping("/count")
  public ResponseEntity<Long> count() {
    return ResponseEntity.ok(diplomeService.count());
  }
}
