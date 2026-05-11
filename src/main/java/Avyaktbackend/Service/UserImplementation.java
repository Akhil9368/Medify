package Avyaktbackend.Service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import Avyaktbackend.Dao.UserRepository;
import Avyaktbackend.Dto.SetPasswordRequest;
import Avyaktbackend.entity.Role;
import Avyaktbackend.entity.User;


@Service
public class UserImplementation implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;


	
	@Override
	public User saveOrUpdateUser(String email, String name) {

		Optional<User> optionalUser = userRepository.findByEmail(email);
	    if (optionalUser.isPresent()) {
	        return optionalUser.get();
	    } else {
	        User newUser = new User();
	        newUser.setEmail(email);
	        newUser.setName(name);
	        newUser.setPassword(null);
	        newUser.setRole(Role.USER);

	        return userRepository.save(newUser);
	    }
    }

	@Override
	public String setPassword(SetPasswordRequest request) {
		String returndata = "";
		
		try {
			String email = request.getEmail();
			String password = request.getPassword();
			System.out.print("The Email and password is :" + email  + ":" +  password);
			Optional<User> optionalUser = userRepository.findByEmail(email);
			if(optionalUser.isPresent()) {
				User user = optionalUser.get();
	            String encodedPassword = passwordEncoder.encode(password);
	            user.setPassword(encodedPassword);
	            userRepository.save(user);
				returndata =  "Password updated successfully";
			}				
		}catch (Exception e) {
			 e.printStackTrace();
			 returndata = "Error occurred";
			
		}
		 return returndata;
		
	}

}
