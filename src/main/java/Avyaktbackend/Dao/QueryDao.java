package Avyaktbackend.Dao;


import java.util.List;

import Avyaktbackend.entity.Inquires;



public interface QueryDao {

	Inquires saveInquryData(Inquires request);

	List<Inquires> getList();

	boolean updateRequest(Long id);

}
