package Avyaktbackend.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import Avyaktbackend.Dao.AudioDao;
import Avyaktbackend.entity.Audio;
import Avyaktbackend.entity.Library;
import Avyaktbackend.entity.Playlist;


@Service
public class AudioServiceImpl implements AudioService {

    @Autowired
    private AudioDao audioDao;
    
    private final String uploadDir = System.getProperty("user.home") + "/avyakt/uploads/";

    @Override
    public List<Audio> search(String searchText) {
        return audioDao.getSearchAudioByKeyword(searchText);
    }

	@Override
	public Audio saveAudio(String title, String description, String keywords, MultipartFile audioFile,
			MultipartFile imageFile) throws IOException {
		
				String audioFileName = UUID.randomUUID() + "_" + audioFile.getOriginalFilename();
		        String imageFileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();

		        Path audioPath = Paths.get(uploadDir + "audio/" + audioFileName);
		        Path imagePath = Paths.get(uploadDir + "images/" + imageFileName);

		        Files.createDirectories(audioPath.getParent());
		        Files.createDirectories(imagePath.getParent());

		        Files.copy(audioFile.getInputStream(), audioPath, StandardCopyOption.REPLACE_EXISTING);
		        Files.copy(imageFile.getInputStream(), imagePath, StandardCopyOption.REPLACE_EXISTING);

		        Audio audio = new Audio();
		        audio.setTitle(title);
		        audio.setDescription(description);
		        audio.setKeywords(keywords);
		        audio.setFileUrl("/uploads/audio/" + audioFileName);
		        audio.setImageloc("/uploads/images/" + imageFileName);

		        return audioDao.save(audio);
		    }

	@Override
	public boolean addLibrary(Library library) {
		return audioDao.saveLibray(library);
	 }

	@Override
	public boolean addPlayList(Playlist playlist) {
		return audioDao.savePlaylist(playlist);
	}

	@Override
	public List<Audio> getRecommendations(Authentication authentication) {
		String email = authentication.getName();
		
		return audioDao.getRecommendations(email);
	}
	}


