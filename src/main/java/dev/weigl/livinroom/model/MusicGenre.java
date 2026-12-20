package dev.weigl.livinroom.model;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MusicGenre extends Genre {
    public MusicGenre(String name) {
        super(name);
    }
}
