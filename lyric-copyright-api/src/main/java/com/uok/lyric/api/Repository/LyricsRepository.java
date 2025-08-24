package com.uok.lyric.api.Repository;

import com.uok.lyric.api.Model.Lyrics;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LyricsRepository extends MongoRepository<Lyrics, String> {
}
