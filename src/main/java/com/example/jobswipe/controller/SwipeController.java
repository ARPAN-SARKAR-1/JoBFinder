package com.example.jobswipe.controller;

import com.example.jobswipe.model.Swipe;
import com.example.jobswipe.service.SwipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/swipe")
public class SwipeController {

    @Autowired
    private SwipeService swipeService;

    @PostMapping
    public ResponseEntity<String> swipe(@RequestBody Swipe swipe) {
        swipeService.saveSwipe(swipe);
        boolean isMatch = swipeService.checkMatch(swipe);

        if (isMatch) {
            swipeService.createMatch(swipe);
            return ResponseEntity.ok("MATCH");
        }

        return ResponseEntity.ok("SWIPE_SAVED");
    }
}
