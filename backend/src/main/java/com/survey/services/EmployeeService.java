package com.survey.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.survey.dto.EmployeeDTO;
import com.survey.entity.Employee;
import com.survey.entity.Presenty;
import com.survey.entity.User;
import com.survey.repo.EmployeeRepository;
import com.survey.repo.PresentyRepository;
import com.survey.repo.UserRepository;

@Service
public class EmployeeService {

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PresentyRepository presentyRepository;

    @Autowired
    private ImageService imageService;

    public List<EmployeeDTO> allemps() {
        List<Employee> allEmployees = employeeRepository.findAll();
        return allEmployees.stream()
                .map(source -> mapper.map(source, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public List<EmployeeDTO> getAllAvailableEmployee() {
        List<Employee> allEmployees = employeeRepository.findAll();

        List<Integer> takenEmployees = presentyRepository.findAllTakenEmployee(LocalDateTime.now());

        // Remove employees who are already marked as present
        for (Integer taken : takenEmployees) {
            allEmployees.removeIf(employee -> employee.getId() == taken);
        }

        // Map remaining employees to DTOs
        return allEmployees.stream()
                .map(employee -> mapper.map(employee, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public String saveEmployeeInTeam(List<Integer> list, int userId, MultipartFile imageFile) {

        if (list == null || list.size() == 0 || list.size() > 4 || list.isEmpty()) {
            return "Invalid Team size";
        }
        String imagePath = imageService.uploadTeamImage(userId, imageFile);
        if (imagePath == null) {
            return "Error Saving Image, Employees not added to team";
        }

        try {

            User user = userRepo.findById(userId).orElse(null);
            if (user == null) {
                return "Invalid UserId";
            }
            
            int selectedEmployee = presentyRepository.findAllTakenEmployeeByUserId(LocalDateTime.now(), userId);
            if(selectedEmployee==4 || selectedEmployee >0 ) {
            	 return "User have already submitted Attendance";
            }
            
            
            List<Integer> takenEmployee = presentyRepository.findAllTakenEmployee(LocalDateTime.now());

            StringBuilder result = new StringBuilder(", For UserId " + userId + " added Employee ");
            for (int employeeId : list) {

                Employee employee = employeeRepository.findById(employeeId).orElse(null);
                if (employee == null || takenEmployee.contains(employeeId)) {
                    continue;
                }
                result.append(" ").append(employeeId);

                Presenty presenty = new Presenty(0, employee.getEmpName(), true, LocalDateTime.now(), imagePath, user, employee);

                presentyRepository.save(presenty);
            }

            return "Employee Saved Successfully" + result;
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public Optional<Employee> getEmployeeById(int id) {
        return employeeRepository.findById(id);
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}
