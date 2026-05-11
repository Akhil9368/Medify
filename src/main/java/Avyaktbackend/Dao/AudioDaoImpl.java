package Avyaktbackend.Dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import Avyaktbackend.entity.Audio;
import Avyaktbackend.entity.Library;
import Avyaktbackend.entity.Playlist;
import Avyaktbackend.entity.User;
import Avyaktbackend.entity.UserPreference;
import Avyaktbackend.helpers.NLPRuleBased;


@Repository
public class AudioDaoImpl implements AudioDao {

    @Autowired
    private AudioRepository audioRepository;
    
    @Autowired
    private LibraryRepository libraryRepository;
    
    @Autowired
    private PlaylistRepository playlistRepository;
    
    @Autowired
    private NLPRuleBased nlpRuleBased;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserPreferenceRepository preferenceRepository;


    @Override
    public List<Audio> getSearchAudioByKeyword(String searchText) {
    
    	List<String> keywords = nlpRuleBased.extractKeywords(searchText);
        Set<Audio> result = new HashSet<>();
        for (String keyword : keywords) {
            result.addAll(audioRepository.findByKeywordsContainingIgnoreCaseOrTitleContainingIgnoreCase(keyword, keyword)
            );
        }

        return new ArrayList<>(result);
    }
    

	@Override
	public Audio saveAudio(Audio audio) {
		return audioRepository.save(audio);
	}
	
	@Override
	public Audio save(Audio audio) {
			return audioRepository.save(audio);
	}


	@Override
	public boolean saveLibray(Library library) {
		return libraryRepository.save(library) != null;
	}


	@Override
	public boolean savePlaylist(Playlist playlist) {
		
		return playlistRepository.save(playlist) != null;
	}


	public List<Audio> getRecommendations(String email) {

	    User user = userRepository.findByEmail(email).orElseThrow();
	    List<UserPreference> preferences = preferenceRepository.findByUserId((long) user.getId());
	    List<String> userKeywords = preferences.stream().map(UserPreference::getPreferenceKey).toList();
	    List<Audio> allAudios = audioRepository.findAll();
	    Map<Audio, Integer> scoreMap = new HashMap<>();
	    for (Audio audio : allAudios) {

	        int score = 0;

	        String audioKeywords =  audio.getKeywords().toLowerCase();

	        for (String keyword : userKeywords) {
	            if (audioKeywords.contains(keyword.toLowerCase())) {
	                score += 10;
	            }
	        }

	        if (score > 0) {
	            scoreMap.put(audio, score);
	        }
	    }

	    return scoreMap.entrySet().stream().sorted((a, b) ->b.getValue().compareTo(a.getValue()))
	            .map(Map.Entry::getKey)
	            .toList();
	}
    
    
}
