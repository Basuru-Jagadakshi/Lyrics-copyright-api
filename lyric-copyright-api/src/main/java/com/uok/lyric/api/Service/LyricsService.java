package com.uok.lyric.api.Service;


import com.uok.lyric.api.DTO.LyricsResponse;
import com.uok.lyric.api.Model.Lyrics;
import com.uok.lyric.api.Repository.LyricsRepository;
import org.apache.commons.text.similarity.CosineSimilarity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LyricsService {

    private final LyricsRepository lyricsRepository;

    public LyricsService(LyricsRepository lyricsRepository) {
        this.lyricsRepository = lyricsRepository;
    }

    // Threshold for similarity (0.8 = 80%)
    private static final double SIMILARITY_THRESHOLD = 0.8;

    public LyricsResponse checkAndSaveLyrics(String inputLyric) {
        List<Lyrics> allLyrics = lyricsRepository.findAll();

        for (Lyrics lyric : allLyrics) {
            double similarity = calculateCosineSimilarity(inputLyric, lyric.getContent());
            if (similarity >= SIMILARITY_THRESHOLD) {
                return new LyricsResponse("Copyright", inputLyric);
            }
        }

        // Save if no similar lyric found
        Lyrics newLyric = new Lyrics();
        newLyric.setContent(inputLyric);
        lyricsRepository.save(newLyric);

        return new LyricsResponse("No Copyrights", inputLyric);
    }

    // Convert text into frequency vector and calculate cosine similarity
    private double calculateCosineSimilarity(String text1, String text2) {
        Map<CharSequence, Integer> freq1 = getTermFrequency(text1);
        Map<CharSequence, Integer> freq2 = getTermFrequency(text2);

        CosineSimilarity cosine = new CosineSimilarity();
        return cosine.cosineSimilarity(freq1, freq2);
    }

    private Map<CharSequence, Integer> getTermFrequency(String text) {
        Map<CharSequence, Integer> frequencyMap = new HashMap<>();
        String[] tokens = text.toLowerCase().split("\\s+");

        for (String token : tokens) {
            frequencyMap.put(token, frequencyMap.getOrDefault(token, 0) + 1);
        }
        return frequencyMap;
    }
}
