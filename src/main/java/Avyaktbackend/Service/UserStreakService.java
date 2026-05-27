package Avyaktbackend.Service;

import Avyaktbackend.Dao.UserRepository;
import Avyaktbackend.Dao.UserStreakRepository;
import Avyaktbackend.entity.User;
import Avyaktbackend.entity.UserStreak;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;

@Service
public class UserStreakService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserStreakRepository userStreakRepository;

    @Autowired
    private JwtService jwtService;

    // GET STREAK
    public Map<String, Object> getUserStreak(
            String token) {

        try {

            String jwt = token.substring(7);
            String email =jwtService.extractUsername(jwt);
            User user = userRepository.findByEmail(email).orElseThrow(() ->new RuntimeException("User not found"));
            Optional<UserStreak> streakOptional =userStreakRepository.findById(Long.valueOf(user.getId()));
            if (streakOptional.isEmpty()) {
                return Map.of("streakCount", 0,"joinedDays", List.of());
            }

            UserStreak streak = streakOptional.get();
            return Map.of("streakCount",streak.getStreakCount(),
                          "joinedDays",streak.getJoinedDays(),
                          "lastCompletedDate",streak.getLastCompletedDate()
            );

        } catch (Exception e) {
            throw new RuntimeException("Error fetching streak: "+ e.getMessage()
            );
        }
    }

  
    public Map<String, Object> completeSession(String token) {

        try {

            String jwt = token.substring(7);
            String email = jwtService.extractUsername(jwt);
            User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
            Optional<UserStreak> streakOptional = userStreakRepository.findById(Long.valueOf(user.getId()));
            LocalDate today = LocalDate.now();
            DayOfWeek currentDay = today.getDayOfWeek();

            UserStreak streak;
            if (streakOptional.isEmpty()) {
                streak = new UserStreak();
                streak.setUserId(Long.valueOf(user.getId()));
                streak.setStreakCount(1);
                streak.setLastCompletedDate(today);
                streak.setJoinedDays(new ArrayList<>(List.of(currentDay.toString())));

            } else {

                streak = streakOptional.get();
                LocalDate lastDate = streak.getLastCompletedDate();
                if (today.equals(lastDate)) {

                    return Map.of("message","Session already completed today");
                }

                if (lastDate.plusDays(1).equals(today)) {
                    streak.setStreakCount(streak.getStreakCount() + 1);

                } else {
                    streak.setStreakCount(0);
                }

                streak.setLastCompletedDate(today);

                List<String> joinedDays =streak.getJoinedDays();

                if (!joinedDays.contains(currentDay.toString())) {
                    joinedDays.add(currentDay.toString());
                }

                streak.setJoinedDays(joinedDays);
            }

            userStreakRepository.save(streak);

            return Map.of(
                    "message",
                    "Session completed successfully",

                    "streakCount",
                    streak.getStreakCount(),

                    "joinedDays",
                    streak.getJoinedDays()
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error completing session: "
                            + e.getMessage()
            );
        }
    }
}