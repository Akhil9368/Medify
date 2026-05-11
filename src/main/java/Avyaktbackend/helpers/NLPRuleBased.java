package Avyaktbackend.helpers;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Component;

@Component
public class NLPRuleBased {
	
	private static final Map<String, List<String>> intentMap = Map.ofEntries(

		    Map.entry("calm", List.of("stress", "stressed", "anxiety", "anxious", "overthinking")),
		    Map.entry("sleep", List.of("sleep", "insomnia", "can't sleep", "restless")),
		    Map.entry("focus", List.of("focus", "concentrate", "attention")),
		    Map.entry("motivation", List.of("motivation", "lazy", "discipline", "goal", "inspiration")),
		    Map.entry("happiness", List.of("happy", "joy", "positivity", "smile")),
		    Map.entry("confidence", List.of("confidence", "self doubt", "fear", "nervous")),
		    Map.entry("energy", List.of("tired", "low energy", "fatigue", "burnout")),
		    Map.entry("anger-management", List.of("angry", "anger", "frustrated", "irritated")),
		    Map.entry("relationship-healing", List.of("relationship", "breakup", "heartbroken", "love")),
		    Map.entry("self-love", List.of("self love", "self care", "self worth")),
		    Map.entry("morning-energy", List.of("morning", "wake up", "routine")),
		    Map.entry("fitness", List.of("fitness", "exercise", "workout", "yoga")),
		    Map.entry("nature-sounds", List.of("rain", "ocean", "forest", "nature")),
		    Map.entry("breathing", List.of("breathing", "breath", "deep breathing")),
		    Map.entry("kids-meditation", List.of("kids", "child", "parenting")),
		    Map.entry("healing", List.of("healing", "trauma", "recovery")),
		    Map.entry("gratitude", List.of("gratitude", "thankful", "blessed"))

		);
	
	public List<String> extractKeywords(String input) {
	    input = input.toLowerCase();

	    Set<String> keywords = new HashSet<>();

	    for (Map.Entry<String, List<String>> entry : intentMap.entrySet()) {
	        for (String word : entry.getValue()) {
	            if (input.contains(word)) {
	                keywords.add(entry.getKey());
	                break;
	            }
	        }
	    }

	    return new ArrayList<>(keywords);
	}
	
}
