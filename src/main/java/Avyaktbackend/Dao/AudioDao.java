package Avyaktbackend.Dao;

import java.util.List;


import Avyaktbackend.entity.Audio;
import Avyaktbackend.entity.Library;
import Avyaktbackend.entity.Playlist;

public interface AudioDao {
    List<Audio> getSearchAudioByKeyword(String searchText);
	Audio saveAudio(Audio audio);
	Audio save(Audio audio);
	boolean saveLibray(Library library);
	boolean savePlaylist(Playlist playlist);
	List<Audio> getRecommendations(String email);
	
}
