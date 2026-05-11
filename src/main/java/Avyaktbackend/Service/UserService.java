package Avyaktbackend.Service;

import java.util.Map;

import Avyaktbackend.Dto.SetPasswordRequest;
import Avyaktbackend.entity.User;

public interface UserService{
	
	public User saveOrUpdateUser(String UserEmail , String UserName);

	public String setPassword(SetPasswordRequest request);

}
