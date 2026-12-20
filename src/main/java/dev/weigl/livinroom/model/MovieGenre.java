package dev.weigl.livinroom.model;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MovieGenre extends Genre {
    public MovieGenre(String name) {
        super(name);
    }
}
