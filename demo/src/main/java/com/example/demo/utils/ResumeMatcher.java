package com.example.demo.utils;

import java.util.*;

public class ResumeMatcher {

    // Inner class to hold both score and missing keywords
    public static class MatchResult {
        private double score;
        private List<String> missingKeywords;

        public MatchResult(double score, List<String> missingKeywords) {
            this.score = score;
            this.missingKeywords = missingKeywords;
        }

        public double getScore() {
            return score;
        }

        public List<String> getMissingKeywords() {
            return missingKeywords;
        }
    }

    // Main matching method
    public static MatchResult calculateMatchWithMissing(List<String> resumeWords, List<String> jdWords) {
        Set<String> resumeWordSet = new HashSet<>(resumeWords);
        Set<String> jdWordSet = new HashSet<>(jdWords);

        int matchCount = 0;
        List<String> missingKeywords = new ArrayList<>();

        for (String word : jdWordSet) {
            if (resumeWordSet.contains(word)) {
                matchCount++;
            } else {
                missingKeywords.add(word);
            }
        }

        double score = jdWordSet.isEmpty() ? 0.0 : ((double) matchCount / jdWordSet.size()) * 100;
        score = Math.round(score * 100.0) / 100.0;

        return new MatchResult(score, missingKeywords);
    }
}
