package com.example.hostel.service;
import com.example.hostel.dto.HostelStudentRequest;
import com.example.hostel.entity.HostelStudent;
import com.example.hostel.repository.HostelRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.time.LocalDate;
import java.util.List;
@Service
public class HostelService {
 private final HostelRepository repository;
 public HostelService(HostelRepository repository){this.repository=repository;}
 public List<HostelStudent> getAll(){return repository.findAll();}
 public HostelStudent getById(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));}
 public HostelStudent create(HostelStudentRequest r){return save(new HostelStudent(),r);}
 public HostelStudent update(Long id, HostelStudentRequest r){return save(getById(id),r);}
 private HostelStudent save(HostelStudent s, HostelStudentRequest r){
  if(r.getFeesPaid()>r.getTotalFees()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Fees paid cannot exceed total fees");
  s.setStudentName(r.getStudentName().trim()); s.setRoomNumber(r.getRoomNumber().trim().toUpperCase());
  s.setAdmissionDate(r.getAdmissionDate()); s.setTotalFees(r.getTotalFees()); s.setFeesPaid(r.getFeesPaid());
  s.setPendingFees(r.getTotalFees()-r.getFeesPaid()); return repository.save(s);
 }
 public void delete(Long id){repository.delete(getById(id));}
 public List<HostelStudent> pending(){return repository.findByPendingFeesGreaterThan(0);}
 public List<HostelStudent> room(String room){return repository.findByRoomNumberIgnoreCase(room);}
 public List<HostelStudent> admissions(LocalDate start, LocalDate end){
  if(start.isAfter(end)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Start date must be on or before end date");
  return repository.findByAdmissionDateBetween(start,end);
 }
}
