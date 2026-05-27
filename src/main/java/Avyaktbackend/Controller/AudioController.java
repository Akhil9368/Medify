package Avyaktbackend.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestBody;
import Avyaktbackend.Service.AudioService;
import Avyaktbackend.Service.DailyRecomendationService;
import Avyaktbackend.entity.Audio;
import Avyaktbackend.entity.DailyRecomendation;
import Avyaktbackend.entity.Library;
import Avyaktbackend.entity.Playlist;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;


@RestController
@RequestMapping("/v1/api/")
public class AudioController {
	
	    @Autowired
	    private AudioService audioService;

	    
	    @Autowired
	  	private DailyRecomendationService dailyRecomendation;
	    
	    @GetMapping("/audios/search")
	    public List<Audio> search(@RequestParam String q) {
	        return audioService.search(q);
	    }
	    
	    @PostMapping(value = "/audios/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	    public Audio uploadAudio(@RequestParam("title") String title, @RequestParam("description") String description,
	            @RequestParam("keywords") String keywords,@RequestParam("audioFile") MultipartFile audioFile,
	            @RequestParam("imageFile") MultipartFile imageFile) throws IOException {
         try {
	        return audioService.saveAudio(title,description,keywords,audioFile,imageFile);
         }catch(Exception e) {
        	 return null;
         }
	    }
	    
	    @PostMapping(value= "/library/addLibrary")
	    public boolean addLibarary(@RequestBody Library library) {
	    	try {
	    	boolean resultValue = audioService.addLibrary(library);
			return resultValue;
	    	}catch(Exception e) {
	    	return false;
	    	}
	    	
	    }
	    @PostMapping(value= "playlist/addPlaylist")
	    public boolean addPlaylist(@RequestBody Playlist playlist) {
	    	try {
	    	boolean resultValue = audioService.addPlayList(playlist);
			return resultValue;
	    	}catch(Exception e) {
	    	return false;
	    	}
	    	
	    }
	    
	    
	    @GetMapping("/recommendations")
	    public List<Audio> getRecommendations(Authentication authentication) {
	        return audioService.getRecommendations(authentication);
	    }
	
	  
		
		@GetMapping("/dailyRecomendation")
		public DailyRecomendation getDailyAudio() {
			DailyRecomendation recomendation = null;
			try {
				recomendation = dailyRecomendation.getDailyAudio();
				
			}catch(Exception e) {
				
			}
			return recomendation;
		}
	

}
