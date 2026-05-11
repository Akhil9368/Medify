package Avyaktbackend.Dto;


import java.util.List;

public class PreferenceRequest {

    private List<String> goals;
    private String mood;
    private String meditationTime;
    private String duration;
    private String audioType;

    public List<String> getGoals() {
        return goals;
    }

    public void setGoals(List<String> goals) {
        this.goals = goals;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getMeditationTime() {
        return meditationTime;
    }

    public void setMeditationTime(String meditationTime) {
        this.meditationTime = meditationTime;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getAudioType() {
        return audioType;
    }

    public void setAudioType(String audioType) {
        this.audioType = audioType;
    }
}