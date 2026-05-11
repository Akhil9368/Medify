package Avyaktbackend.Service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import Avyaktbackend.Dao.UserPreferenceRepository;
import Avyaktbackend.Dto.PreferenceRequest;
import Avyaktbackend.entity.UserPreference;


@Service
public class UserPreferenceService {

    private final UserPreferenceRepository repository;
    public UserPreferenceService(UserPreferenceRepository repository) {
        this.repository = repository;
    }

    public void savePreferences(Long userId, PreferenceRequest request) {
        repository.deleteByUserId(userId);
        List<UserPreference> preferences = new ArrayList<>();
        if (request.getGoals() != null) {
            for (String goal : request.getGoals()) {
                preferences.add(
                    new UserPreference(
                        null,
                        userId,
                        "goals",
                        goal
                    )
                );
            }
        }

        addPreference(preferences, userId, "mood", request.getMood());
        addPreference(preferences, userId, "meditationTime",request.getMeditationTime());
        addPreference(preferences, userId, "duration",request.getDuration());
        addPreference(preferences, userId, "audioType",request.getAudioType());
        repository.saveAll(preferences);
    }

    private void addPreference(List<UserPreference> list,Long userId,String key,String value) {
        if (value != null && !value.isEmpty()) {
            list.add(new UserPreference(null,userId,key,value)
            );
        }
    }
}