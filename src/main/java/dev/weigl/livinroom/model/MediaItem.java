package dev.weigl.livinroom.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class MediaItem<G extends Genre, P extends Person> implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(min = 2, max = 80)
    private String title;

    @Size(min = 2, max = 200)
    private String description;

    @ManyToMany
    private Set<G> genres = new LinkedHashSet<>();

    @ManyToMany
    private List<P> creators = new ArrayList<>();

    private LocalDate releaseDate;

    public MediaItem(String title) {
        this.title = title;
    }

    public final void addGenres(Collection<G> genres) {
        Objects.requireNonNull(genres, "genres cannot be null");
        this.genres.addAll(genres);
    }

    public final void addCreators(List<P> creators) {
        Objects.requireNonNull(creators, "writers cannot be null");
        this.creators.addAll(creators);
    }

    public final int countCreators() {
        return creators.size();
    }

    public final P removeCreator(P creator) {
        if (!creators.remove(creator)) {
            throw new IllegalArgumentException("could not remove creator " + creator);
        }

        return creator;
    }
}
