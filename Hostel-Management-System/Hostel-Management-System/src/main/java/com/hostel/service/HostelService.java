package com.hostel.service;

import com.hostel.dto.HostelStudentDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface HostelService {
    HostelStudentDTO addStudent(HostelStudentDTO dto);
    List<HostelStudentDTO> getAllStudents();
    HostelStudentDTO getStudentById(Integer id);
    HostelStudentDTO updateStudent(Integer id, HostelStudentDTO dto);
    void deleteStudent(Integer id);
    BigDecimal getTotalFees();
    Long getNextStudentId();

    List<HostelStudentDTO> getPendingFeesGreaterThan(BigDecimal amount);
    List<HostelStudentDTO> getByRoom(String roomNo);
    List<HostelStudentDTO> getByAdmissionBetween(LocalDate start, LocalDate end);
}
