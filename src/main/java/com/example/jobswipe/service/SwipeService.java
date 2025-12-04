package com.example.jobswipe.service;

import com.example.jobswipe.model.Match;
import com.example.jobswipe.model.Swipe;
import com.example.jobswipe.repository.MatchRepository;
import com.example.jobswipe.repository.SwipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// import java.util.Optional;

@Service
public class SwipeService {

    @Autowired
    private SwipeRepository swipeRepository;

    @Autowired
    private MatchRepository matchRepository;

    public Swipe saveSwipe(Swipe swipe) {
        return swipeRepository.save(swipe);
    }

    public boolean checkMatch(Swipe swipe) {
        // If employee swiped right on job
        if ("employee".equalsIgnoreCase(swipe.getRole()) && "RIGHT".equalsIgnoreCase(swipe.getDirection())) {
            // Check if employer already swiped right on this employee
            // Note: This logic assumes targetId for employee swipe is jobId.
            // We need to find the employer associated with the job to check their swipe.
            // For simplicity in this MVP, let's assume direct user-to-user swiping or
            // simplified logic.
            // A more robust implementation would look up the job, find the employer, and
            // check their swipe.
            return false; // Placeholder for complex logic
        }

        // If employer swipes right on employee
        if ("employer".equalsIgnoreCase(swipe.getRole()) && "RIGHT".equalsIgnoreCase(swipe.getDirection())) {
            // Check if employee already swiped right on this job/employer
            return false; // Placeholder
        }

        return false;
    }

    public void createMatch(Swipe swipe) {
        Match match = new Match();
        // Set match details based on swipe
        matchRepository.save(match);
    }
}
