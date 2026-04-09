package com.survey.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.survey.dto.EmployeeDTO;
import com.survey.dto.LoginRequest;
import com.survey.services.EmployeeService;
import com.survey.services.ImageService;
import com.survey.services.UserService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.MediaType.IMAGE_GIF_VALUE;
import static org.springframework.http.MediaType.IMAGE_JPEG_VALUE;
import static org.springframework.http.MediaType.IMAGE_PNG_VALUE;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

	private final UserService userService;
	private final EmployeeService employeeService;
	private final ImageService imageService;

	public UserController(UserService userService, EmployeeService employeeService, ImageService imageService) {
		this.userService = userService;
		this.employeeService = employeeService;
		this.imageService = imageService;
	}

	@GetMapping("/dto")
	public List<EmployeeDTO> getAllEmployees() {
		return employeeService.allemps(); // Modified method call to match your existing service method
	}

	@GetMapping("/registration-success")
	public String showRegistrationForm() {
		return "registration-success";
	}

	@GetMapping("/login")
	public String showLoginForm() {
		return "login";
	}

	@PostMapping("/final_login")
	public ResponseEntity<String> finalLoginUser(@RequestBody LoginRequest loginRequest) {
		String email = loginRequest.getEmail();
		String password = loginRequest.getPassword();
		Long userId = userService.getUserIdByEmailAndPassword(email, password);
		if (userId != null) {
			return ResponseEntity.ok(userId.toString());
		} else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect email or password");
		}
	}

	// @RequestMapping(value = "/selectemployee/{userid}/{a}/{b}/{c}", method =
	// RequestMethod.POST, consumes = "multipart/form-data")
	@GetMapping("/available-emp")
	public ResponseEntity<List<EmployeeDTO>> getAllAvailableEmployee() {
		return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAllAvailableEmployee());
	}


	@RequestMapping(value = "/selectemployee/{userid}/{a}/{b}/{c}/{d}", method = RequestMethod.POST, consumes = "multipart/form-data")
   	public ResponseEntity<String> saveEmployeeInTeam(@PathVariable(name = "userid") int userid, @PathVariable(name ="a") int a,
   						@PathVariable(name = "b") int b, @PathVariable(name = "c") int c,@PathVariable(name = "d") int d, @RequestParam("imageFile") MultipartFile imageFile) {

   		
   		List<Integer> arrayList = new ArrayList<Integer>();
   		
   		if (a != 0) {
   			arrayList.add(a);
   		}
   		if (b != 0) {
   			arrayList.add(b);
   		}
   		if (c != 0) {
   			arrayList.add(c);
   		}
   		if (d != 0) {
   			arrayList.add(d);
   		}
   		
   		String result=employeeService.saveEmployeeInTeam(arrayList, userid,imageFile);
   		return ResponseEntity.ok(result);
   		
   		
   		
   	}

	
	@RequestMapping(value = "/get_image/{eid}", method = RequestMethod.GET, produces = { IMAGE_GIF_VALUE,
			IMAGE_JPEG_VALUE, IMAGE_PNG_VALUE })
	public ResponseEntity<?> serveEmpImage(@PathVariable(name = "eid") int eid,
			@RequestParam(name = "date") LocalDateTime date) throws IOException {
		return ResponseEntity.ok(imageService.getEmployeeImage(eid, date));
	}
}
