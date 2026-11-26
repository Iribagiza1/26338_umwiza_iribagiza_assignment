package kigali.clinic.rw.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import kigali.clinic.rw.domain.Appointment;
import kigali.clinic.rw.domain.AppointmentStatus;
import kigali.clinic.rw.service.AppointmentService;

@RestController
@RequestMapping (value="/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveAppointment(@RequestBody Appointment appointment, @RequestParam UUID doctorId, @RequestParam UUID patientId){
        String returnedMessage = appServe.saveAppointment(appointment, doctorId, patientId);

        if(returnedMessage.equals("Appointment is saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("Appointment date is required") || returnedMessage.equals("Appointment date cannot be in the past")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }else if(returnedMessage.equals("Doctor is already booked on that date")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllAppointments(){
        List<Appointment> appointments = appServe.getAllAppointments();
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping(value = "/page")
    public ResponseEntity<?> getAppointmentsPage(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "5") int size,
                                                 @RequestParam(defaultValue = "appointmentDate,asc") String sort){
        String[] sortParts = sort.split(",");
        String property = sortParts[0];
        Sort.Direction direction = Sort.Direction.ASC;

        if(sortParts.length > 1 && sortParts[1].equalsIgnoreCase("desc")){
            direction = Sort.Direction.DESC;
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, property));
        Page<Appointment> appointments = appServe.getAppointmentsPage(pageable);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping(value = "/by-status")
    public ResponseEntity<?> getAppointmentsByStatus(@RequestParam AppointmentStatus status){
        List<Appointment> appointments = appServe.getAppointmentsByStatus(status);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping(value = "/between")
    public ResponseEntity<?> getAppointmentsBetween(@RequestParam String start, @RequestParam String end){
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);

        List<Appointment> appointments = appServe.getAppointmentsBetween(startDate, endDate);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping(value = "/stats/by-status")
    public ResponseEntity<?> getAppointmentsCountPerStatus(){
        List<Object[]> results = appServe.getAppointmentsCountPerStatus();
        return new ResponseEntity<>(results, HttpStatus.OK);
    }

    @PatchMapping(value = "/cancel-day")
    public ResponseEntity<?> cancelAppointmentsOfDay(@RequestParam UUID doctorId, @RequestParam String date){
        String returnedMessage = appServe.cancelAppointmentsOfDay(doctorId, LocalDate.parse(date));
        return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
    }

    @DeleteMapping(value = "/cancelled-before")
    public ResponseEntity<?> deleteCancelledBefore(@RequestParam String date){
        String returnedMessage = appServe.deleteCancelledBefore(LocalDate.parse(date));
        return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
    }

    @PatchMapping(value = "/{id}/status")
    public ResponseEntity<?> updateAppointmentStatus(@PathVariable UUID id, @RequestParam AppointmentStatus status){
        String returnedMessage = appServe.updateAppointmentStatus(id, status);

        if(returnedMessage.equals("Appointment status updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The appointment with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @PatchMapping(value = "/{id}/reschedule")
    public ResponseEntity<?> rescheduleAppointment(@PathVariable UUID id, @RequestParam String newDate){
        String returnedMessage = appServe.rescheduleAppointment(id, LocalDate.parse(newDate));

        if(returnedMessage.equals("Appointment rescheduled successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The appointment with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else if(returnedMessage.equals("Doctor is already booked on that date")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getAppointmentById(@PathVariable UUID id){
        Optional<Appointment> appointment = appServe.getAppointmentById(id);

        if(appointment.isPresent()){
            return new ResponseEntity<>(appointment.get(), HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Appointment not found", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/by-doctor/{doctorId}")
    public ResponseEntity<?> getAppointmentsByDoctor(@PathVariable UUID doctorId){
        List<Appointment> appointments = appServe.getAppointmentsByDoctor(doctorId);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping(value = "/by-patient/{patientId}")
    public ResponseEntity<?> getAppointmentsByPatient(@PathVariable UUID patientId){
        List<Appointment> appointments = appServe.getAppointmentsByPatient(patientId);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateAppointment(@PathVariable UUID id, @RequestBody Appointment appointment, @RequestParam(required = false) UUID doctorId, @RequestParam(required = false) UUID patientId){
        String returnedMessage = appServe.updateAppointment(id, appointment, doctorId, patientId);

        if(returnedMessage.equals("Appointment is updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("Appointment date is required")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteAppointment(@PathVariable UUID id){
        String returnedMessage = appServe.deleteAppointment(id);

        if(returnedMessage.equals("Appointment is deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("Appointment not found")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/SCHEDULED/doctor/{doctorId}")
    public ResponseEntity<?> getPendingAppointmentsOfDoctor(@PathVariable UUID doctorId){
        List<Appointment> appointments = appServe.getPendingAppointmentsOfDoctor(doctorId);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping(value = "/SCHEDULED/overdue")
    public ResponseEntity<?> getOverduePendingAppointments(){
        List<Appointment> appointments = appServe.getOverduePendingAppointments();
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping(value = "/count-per-doctor")
    public ResponseEntity<?> getAppointmentsPerDoctor(){
        List<Object[]> results = appServe.getAppointmentsPerDoctor();
        return new ResponseEntity<>(results, HttpStatus.OK);
    }

    @GetMapping(value = "/by-specialization")
    public ResponseEntity<?> getAppointmentsBySpecialization(@RequestParam String name){
        List<Appointment> appointments = appServe.getAppointmentsBySpecialization(name);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping(value = "/page/doctor/{doctorId}")
    public ResponseEntity<?> getDoctorAppointmentsPage(@PathVariable UUID doctorId, @RequestParam(defaultValue = "0") int page){
        Page<Appointment> appointments = appServe.getDoctorAppointmentsPage(doctorId, page);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }
}