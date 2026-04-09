package com.survey.services;

import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.survey.entity.Presenty;
import com.survey.repo.EmployeeRepository;
import com.survey.repo.PresentyRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import jakarta.annotation.PostConstruct;

/**
 * @author Aditya Wakle
 * for uploading and storing image in server
 */
@Service
public class ImageService {

    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private PresentyRepository presentyRepository;
    
	private static String folderLocation ="presenty_images/";
	@PostConstruct
	public void init() {
		System.out.println("in init " + folderLocation);
		// chk if folder exists --yes --continue
		File folder = new File(folderLocation);
		if (folder.exists()) {
			System.out.println("folder exists alrdy !");
		} else {
			// no --create a folder
			folder.mkdir();
			System.out.println("created a folder !");
		}
	}
	
	
	/**
	 * @param userId
	 * @param image
	 * @return
	 * @throws IOException
	 */
	public String uploadTeamImage(int userId,MultipartFile image) {
	    
	
		try {
			if(image==null) {
				return "No Image given";
			}
			 File file = new File(folderLocation.concat(userId+"_"+LocalDate.now().toString()+".jpeg"));
			 
			   try (FileOutputStream fos = new FileOutputStream(file)) {
	                fos.write(image.getBytes());
	            }
			   return file.getPath();	
		} catch (Exception e) {
			 return null;	
		}
     			
	}
	/**
	 * @param userId
	 * @param image
	 * @return
	 * @throws IOException
	 **/
	public byte[] getEmployeeImage(int empId,LocalDateTime date){

			try {
				Presenty presentEmp = presentyRepository.findEmpPresentyRecord(date, empId);
			
				if(presentEmp==null) {
					return null;
				}
				String path = presentEmp.getImage();
				if (path != null) {
					 File file = new File(path);
				        byte[] byteArray = new byte[(int) file.length()]; 
				        try (FileInputStream fis = new FileInputStream(file)) {
				            fis.read(byteArray); 
				        }
				        return byteArray;
				} else {
					return null;
				}
			} catch (Exception e) {
				return null;
			}
	}

}
