package com.uok.lyric.api.DTO;

public class LyricsResponse {

    private String status;
    private String lyric;

    public LyricsResponse() {
    }

    public LyricsResponse(String status, String lyric) {
        this.status = status;
        this.lyric = lyric;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLyric() {
        return lyric;
    }

    public void setLyric(String lyric) {
        this.lyric = lyric;
    }
}
