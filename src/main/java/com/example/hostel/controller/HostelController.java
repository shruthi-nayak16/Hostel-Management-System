package com.example.hostel.controller;
import com.example.hostel.dto.HostelStudentRequest;
import com.example.hostel.entity.HostelStudent;
import com.example.hostel.service.HostelService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/api/v1/hostel-students")
@CrossOrigin
public class HostelController {
 private final HostelService service;
 public HostelController(HostelService service){this.service=service;}
 @GetMapping public List<HostelStudent> all(){return service.getAll();}
 @GetMapping("/{id}") public HostelStudent one(@PathVariable Long id){return service.getById(id);}
 @PostMapping public HostelStudent create(@Valid @RequestBody HostelStudentRequest request){return service.create(request);}
 @PutMapping("/{id}") public HostelStudent update(@PathVariable Long id,@Valid @RequestBody HostelStudentRequest request){return service.update(id,request);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
 @GetMapping("/reports/pending-fees") public List<HostelStudent> pending(){return service.pending();}
 @GetMapping("/reports/room") public List<HostelStudent> room(@RequestParam String roomNo){return service.room(roomNo);}
 @GetMapping("/reports/admissions") public List<HostelStudent> admissions(
  @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate start,
  @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate end){return service.admissions(start,end);}
}
