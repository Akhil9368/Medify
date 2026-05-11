package Avyaktbackend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Avyaktbackend.Dao.QueryDao;
import Avyaktbackend.entity.Inquires;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class InquriesServImpl implements InquiresService {
	
	@Autowired
	private QueryDao queryDao;
	

	@Override
	public boolean saveInquryData(Inquires request) {
		try {
			Inquires result = queryDao.saveInquryData(request);
			if (result != null) {
				return true;
			}
			
		}catch(Exception e) {
			
		}
		
		return false;
	}


	@Override
	public List<Inquires> getList(){
		try {
			
			return queryDao.getList();
		}catch (Exception e) {
			return null;
		}

	}


	@Override
	public boolean updateRequest(Long id) {
		try {
			return queryDao.updateRequest(id);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	

}
