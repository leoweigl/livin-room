package dev.weigl.livinroom.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;
import java.time.LocalDate;
import java.util.*;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class MusicRelease extends PlayableItem<MusicGenre, Artist> {
    @Enumerated(EnumType.STRING)
    private ReleaseType type;

    @Setter
    private MusicFormat musicFormat;

    public MusicRelease(String title, Duration duration) {
        super(title, duration);
    }
}
