package com.tppartdeux.edoctorat.controller.condidat;

import com.tppartdeux.edoctorat.dto.ResultDTO;
import com.tppartdeux.edoctorat.dto.professeur.NotificationResponse;
import com.tppartdeux.edoctorat.service.DtoMapperService;
import com.tppartdeux.edoctorat.service.candidat.NotificationService;
import com.tppartdeux.edoctorat.model.candidat.Notification;
import com.tppartdeux.edoctorat.service.candidat.CandidatService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class NotificationController {

    @Autowired
    private final NotificationService notificationService;
    @Autowired
    private final CandidatService candidatService;
    private final DtoMapperService dtoMapperService;

    @GetMapping("/get-candidat-notifications")
    public ResponseEntity<ResultDTO<NotificationResponse>> getCandidatNotifications() {
        List<Notification> notifications = notificationService.findAll();
        List<NotificationResponse> responses = notifications.stream()
            .map(notification -> {
                NotificationResponse response = new NotificationResponse();
                response.setId(notification.getId());
                response.setType(notification.getType());
                return response;
            })
            .collect(Collectors.toList());
        return ResponseEntity.ok(ResultDTO.of(responses));
    }

    //CRUD Functions
    // Create
    @PostMapping("/candidat/notifications")
    public ResponseEntity<NotificationResponse> create(@RequestBody Notification notification) {
        Notification created = notificationService.create(notification);
        NotificationResponse response = new NotificationResponse();
        response.setId(created.getId());
        response.setType(created.getType());
        // Note: We're not setting commission and sujet in the response DTO as per the existing DTO structure
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Read All
    @GetMapping("/candidat/notifications")
    public ResponseEntity<List<NotificationResponse>> findAll() {
        List<Notification> notifications = notificationService.findAll();
        List<NotificationResponse> responses = notifications.stream()
            .map(notification -> {
                NotificationResponse response = new NotificationResponse();
                response.setId(notification.getId());
                response.setType(notification.getType());
                return response;
            })
            .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    // Read By ID
    @GetMapping("/candidat/notifications/{id}")
    public ResponseEntity<NotificationResponse> findById(@PathVariable Long id) {
        return notificationService.findById(id)
                .map(notification -> {
                    NotificationResponse response = new NotificationResponse();
                    response.setId(notification.getId());
                    response.setType(notification.getType());
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Read By Candidat
    @GetMapping("/candidat/notifications/candidat/{candidatId}")
    public ResponseEntity<List<NotificationResponse>> findByCandidat(@PathVariable Long candidatId) {
        return candidatService.findById(candidatId)
                .map(candidat -> {
                    List<Notification> notifications = notificationService.findByCandidat(candidat);
                    List<NotificationResponse> responses = notifications.stream()
                        .map(notification -> {
                            NotificationResponse response = new NotificationResponse();
                            response.setId(notification.getId());
                            response.setType(notification.getType());
                            return response;
                        })
                        .collect(Collectors.toList());
                    return ResponseEntity.ok(responses);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Read By Type
    @GetMapping("/candidat/notifications/type/{type}")
    public ResponseEntity<List<NotificationResponse>> findByType(@PathVariable String type) {
        List<Notification> notifications = notificationService.findByType(type);
        List<NotificationResponse> responses = notifications.stream()
            .map(notification -> {
                NotificationResponse response = new NotificationResponse();
                response.setId(notification.getId());
                response.setType(notification.getType());
                return response;
            })
            .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    // Update
    @PutMapping("/candidat/notifications/{id}")
    public ResponseEntity<NotificationResponse> update(@PathVariable Long id, @RequestBody Notification notification) {
        try {
            Notification updated = notificationService.update(id, notification);
            NotificationResponse response = new NotificationResponse();
            response.setId(updated.getId());
            response.setType(updated.getType());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete
    @DeleteMapping("/candidat/notifications/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            notificationService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete All
    @DeleteMapping("/candidat/notifications")
    public ResponseEntity<Void> deleteAll() {
        notificationService.deleteAll();
        return ResponseEntity.noContent().build();
    }

    // Count
    @GetMapping("/candidat/notifications/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(notificationService.count());
    }
}
