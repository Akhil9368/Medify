package Avyaktbackend.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import Avyaktbackend.entity.DailyRecomendation;


@Repository
public class DailyRecomendationDaoImpl implements DailyRecomendationDao{
	
	@Autowired
    private DailRecomendationRepository repository;

	@Override
	public DailyRecomendation getDailyRecomendation() {
		return repository.findTopByOrderByIdDesc();
	}

}
