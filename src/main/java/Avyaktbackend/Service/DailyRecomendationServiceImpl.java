package Avyaktbackend.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Avyaktbackend.Dao.DailyRecomendationDao;
import Avyaktbackend.entity.DailyRecomendation;

@Service
public class DailyRecomendationServiceImpl implements DailyRecomendationService {
	
	@Autowired
	private DailyRecomendationDao dailyRecomendationDao;

	@Override
	public DailyRecomendation getDailyAudio() {
		
		return dailyRecomendationDao.getDailyRecomendation();
	}
}