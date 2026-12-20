package dev.weigl.livinroom.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class Movie extends PlayableItem<MovieGenre, Director> {
    @Enumerated(EnumType.STRING)
    private MovieFormat movieFormat;

    public Movie(String title, Duration duration, MovieFormat movieFormat) {
        super(title, duration);
        this.movieFormat = movieFormat;
    }
}
