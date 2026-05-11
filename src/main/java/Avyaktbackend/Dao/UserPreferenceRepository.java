package Avyaktbackend.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Avyaktbackend.entity.UserPreference;

public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {

List<UserPreference> findByUserId(Long userId);
void deleteByUserId(Long userId);

}
