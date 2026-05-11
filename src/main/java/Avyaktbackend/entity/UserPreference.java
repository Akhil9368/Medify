package Avyaktbackend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_preferences")
public class UserPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "preference_key")
    private String preferenceKey;
    
    @Column(name = "preference_value")
    private String preferenceValue;
    
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getPreferenceKey() {
		return preferenceKey;
	}

	public void setPreferenceKey(String preferenceKey) {
		this.preferenceKey = preferenceKey;
	}

	public String getPreferenceValue() {
		return preferenceValue;
	}

	public void setPreferenceValue(String preferenceValue) {
		this.preferenceValue = preferenceValue;
	}

	public UserPreference() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserPreference(Long id, Long userId, String preferenceKey, String preferenceValue) {
		super();
		this.id = id;
		this.userId = userId;
		this.preferenceKey = preferenceKey;
		this.preferenceValue = preferenceValue;
	}

	

	
    
    
}
