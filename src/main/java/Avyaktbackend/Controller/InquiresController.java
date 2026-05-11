package Avyaktbackend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Avyaktbackend.Service.InquiresService;
import Avyaktbackend.entity.Inquires;

@RestController
@RequestMapping("/Inquires")
public class InquiresController {
	
	@Autowired
	private InquiresService inqueryService;
	
	@PostMapping("/saveInquiryData")
	public boolean saveInquryData(@RequestBody Inquires inquery) {
		
		try {
			boolean isSave = inqueryService.saveInquryData(inquery);
			if (isSave) {
				return true;
			}
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println("Error while saving the form ...");		
		}
		return false;
		
	}
	
	@GetMapping("/getInquires")
	public List<Inquires> getInquireis(){
		
		List<Inquires> list = null;
		
		try {
			list = inqueryService.getList();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	@PostMapping("/updateReview")
	public boolean isUpdate(@RequestBody Long id) {
		try {
			
			boolean isUpdate = inqueryService.updateRequest(id);
			return isUpdate;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	

}
