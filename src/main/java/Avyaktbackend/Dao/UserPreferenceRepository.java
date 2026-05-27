package Avyaktbackend.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import Avyaktbackend.entity.UserPreference;

public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {

List<UserPreference> findByUserId(Long userId);

@Transactional
void deleteByUserId(Long userId);

}
