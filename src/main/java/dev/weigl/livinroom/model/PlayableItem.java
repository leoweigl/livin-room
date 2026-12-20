package dev.weigl.livinroom.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.time.DurationMax;
import org.hibernate.validator.constraints.time.DurationMin;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Set;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public abstract class PlayableItem<G extends Genre, P extends Person> extends MediaItem<G, P> {
    @Column(nullable = false)
    @NotNull
    private Duration duration;

    public PlayableItem(String title, Duration duration) {
        super(title);
        this.duration = duration;
    }
}
