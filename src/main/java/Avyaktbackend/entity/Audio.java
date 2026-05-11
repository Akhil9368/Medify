package Avyaktbackend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Audio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String fileUrl;
    private String keywords;
    private String topic;
    @Column(name = "imageloc")
	private String imageloc;
	private String description;
    
    public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImageloc() {
		return imageloc;
	}
	public Audio(Long id, String title, String fileUrl, String keywords, String topic, String imageloc,
			String description) {
		super();
		this.id = id;
		this.title = title;
		this.fileUrl = fileUrl;
		this.keywords = keywords;
		this.topic = topic;
		this.imageloc = imageloc;
		this.description = description;
	}
	public void setImageloc(String imageloc) {
		this.imageloc = imageloc;
	}

    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getFileUrl() {
		return fileUrl;
	}
	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}
	public String getKeywords() {
		return keywords;
	}
	public void setKeywords(String keywords) {
		this.keywords = keywords;
	}
	public String getTopic() {
		return topic;
	}
	public Audio() {
		super();
		
	}
	public void setTopic(String topic) {
		this.topic = topic;
	}

    
}