package Avyaktbackend.Controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Avyaktbackend.Dao.UserRepository;
import Avyaktbackend.Dao.UserStreakRepository;
import Avyaktbackend.Dto.PreferenceRequest;
import Avyaktbackend.Dto.RegisterRequest;
import Avyaktbackend.Dto.SetPasswordRequest;
import Avyaktbackend.Service.JwtService;
import Avyaktbackend.Service.UserPreferenceService;
import Avyaktbackend.Service.UserService;
import Avyaktbackend.Service.UserStreakService;
import Avyaktbackend.entity.Role;
import Avyaktbackend.entity.User;
import Avyaktbackend.entity.UserStreak;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	 @Autowired
	 private JwtService jwtService;
	 
	 @Autowired
	 private UserPreferenceService service;
	 
	 @Autowired
	 private UserStreakRepository userStreakRepository;
	 
	 @Autowired
	 private UserStreakService userStreakService;
	
	@PostMapping("/setPassword")
	public ResponseEntity<?> savePassword(@RequestBody SetPasswordRequest request) {
	    try {
	        String response = userService.setPassword(request);
	        String token = "";
	        if (response.equalsIgnoreCase("Password updated successfully")) {
	        	User userEntity = userRepository.findByEmail(request.getEmail())
	        	        .orElseThrow(() -> new RuntimeException("User not found"));
	        	token = jwtService.generateToken(userEntity);
	        }
	        return ResponseEntity.ok(Map.of("token", token));
	    } catch (Exception e) {
	    	 e.printStackTrace(); 
	    	 return ResponseEntity.badRequest().body("Error saving password");
	        
	    }
	}
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

	    if(userRepository.findByEmail(request.getEmail()).isPresent()) {
	        return ResponseEntity.badRequest()
	                .body("User already exists");
	    }

	    User user = new User();

	    user.setName(request.getFullName());
	    user.setEmail(request.getEmail());
	    user.setPassword(passwordEncoder.encode(request.getPassword()));
	    user.setRole(Role.USER);
	    userRepository.save(user);
	    String token = jwtService.generateToken(user);

	    return ResponseEntity.ok(
	        Map.of(
	            "token", token,
	            "message", "Registered successfully"
	        )
	    );
	}


   @PostMapping("/preferences")
   public ResponseEntity<?> savePreferences(@RequestBody PreferenceRequest request) {
	        Long userId = 1L;
	        service.savePreferences(userId, request);
	        return ResponseEntity.ok("Preferences saved");
	    }
	

   @GetMapping("/streak")
   public ResponseEntity<?> getUserStreak(@RequestHeader("Authorization") String token) {
       try {
    	   return ResponseEntity.ok(userStreakService.getUserStreak(token));
       } catch (Exception e) {
           return ResponseEntity.status(500).body("Error fetching streak");
       }
   }
   
   @PostMapping("/complete-session")
   public ResponseEntity<?> completeSession(@RequestHeader("Authorization") String token) {
       try {
           return ResponseEntity.ok(userStreakService.completeSession(token));

       } catch (Exception e) {
           return ResponseEntity.status(500).body(e.getMessage());
       }
   }
}


	
