package Avyaktbackend.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import Avyaktbackend.entity.Library;

public interface LibraryRepository extends JpaRepository<Library, Long> {

}
