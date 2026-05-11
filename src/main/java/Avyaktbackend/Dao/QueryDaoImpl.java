package Avyaktbackend.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import Avyaktbackend.entity.Inquires;

@Repository
public class QueryDaoImpl implements QueryDao{
	
	@Autowired
	private QueryRepository queryRepository;


	@Override
	public Inquires saveInquryData(Inquires request) {
		Inquires querires = null;
		try {
			querires =  queryRepository.save(request);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return querires;
	}


	@Override
	public List<Inquires> getList() {
		try {
			return queryRepository.findAll();
		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}


	@Override
	public boolean updateRequest(Long id) {
		try {
			 Inquires inquiry = queryRepository.findById(id)
		                .orElseThrow(() -> new RuntimeException("Inquiry not found with id: " + id));

		        inquiry.setIsReview(true);  
		        queryRepository.save(inquiry);
		        return true;
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

}
