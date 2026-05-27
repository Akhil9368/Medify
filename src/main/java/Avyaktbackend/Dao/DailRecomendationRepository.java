package Avyaktbackend.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import Avyaktbackend.entity.DailyRecomendation;


public interface DailRecomendationRepository extends JpaRepository<DailyRecomendation, Long>  {
	
	DailyRecomendation findTopByOrderByIdDesc();

}
