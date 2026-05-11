package Avyaktbackend.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import Avyaktbackend.entity.Playlist;

public interface PlaylistRepository extends JpaRepository<Playlist, Long>{

}
