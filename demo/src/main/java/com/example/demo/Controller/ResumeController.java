package com.example.demo.Controller;

import com.example.demo.utils.ResumeMatcher;
import com.example.demo.utils.ResumeMatcher.MatchResult;
import com.example.demo.utils.ResumeParser;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/resume")
@CrossOrigin(origins = "*")  // Allow all during development
public class ResumeController {

    // Extract Words from Resume
    @PostMapping("/upload")
    public ResponseEntity<Object> uploadResume(@RequestParam("file") MultipartFile file) {
        try {
            String text = ResumeParser.extractText(file);
            List<String> words = ResumeParser.extractWords(text);
            return ResponseEntity.ok(words);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to extract resume text");
        }
    }

    // Match Resume with Job Description and return score + missing keywords
    @PostMapping("/match")
    public ResponseEntity<Object> matchResumeToJD(
            @RequestParam("file") MultipartFile file,
            @RequestParam("jd") String jobDescription) {

        try {
            String resumeText = ResumeParser.extractText(file);
            List<String> resumeWords = ResumeParser.extractWords(resumeText);
            List<String> jdWords = ResumeParser.extractWords(jobDescription);

            MatchResult result = ResumeMatcher.calculateMatchWithMissing(resumeWords, jdWords);

            // Create a response map
            Map<String, Object> response = new HashMap<>();
            response.put("matchScore", result.getScore());
            response.put("missingKeywords", result.getMissingKeywords());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to match resume to job description");
        }
    }
}
