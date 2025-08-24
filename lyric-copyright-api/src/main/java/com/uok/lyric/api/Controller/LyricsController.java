package com.uok.lyric.api.Controller;


import com.uok.lyric.api.DTO.LyricsResponse;
import com.uok.lyric.api.Service.LyricsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lyrics")
public class LyricsController {

    private final LyricsService lyricsService;

    public LyricsController(LyricsService lyricsService) {
        this.lyricsService = lyricsService;
    }

    @PostMapping("/check")
    public ResponseEntity<LyricsResponse> checkLyrics(@RequestBody String lyric) {
        LyricsResponse result = lyricsService.checkAndSaveLyrics(lyric);
        return ResponseEntity.ok(result);
    }
}
