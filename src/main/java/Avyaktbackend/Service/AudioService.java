package Avyaktbackend.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.multipart.MultipartFile;

import Avyaktbackend.entity.Audio;
import Avyaktbackend.entity.Library;
import Avyaktbackend.entity.Playlist;

public interface AudioService {
	
    List<Audio> search(String searchText);
	Audio saveAudio(String title, String description, String keywords, MultipartFile audioFile,MultipartFile imageFile) throws IOException;
	boolean addLibrary(Library library);
	boolean addPlayList(Playlist playlist);
	List<Audio> getRecommendations(Authentication authentication);
}