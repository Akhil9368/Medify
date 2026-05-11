package Avyaktbackend.Service;

import java.util.List;
import Avyaktbackend.entity.Inquires;


public interface InquiresService {
	
	public boolean saveInquryData(Inquires request);

	public List<Inquires> getList();

	public boolean updateRequest(Long id);

}
