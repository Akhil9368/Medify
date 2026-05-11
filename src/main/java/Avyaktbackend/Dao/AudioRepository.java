package Avyaktbackend.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Avyaktbackend.entity.Audio;

public interface AudioRepository extends JpaRepository<Audio, Long> {

    List<Audio> findByKeywordsContainingIgnoreCaseOrTitleContainingIgnoreCase(
            String keyword, String title
    );
}
