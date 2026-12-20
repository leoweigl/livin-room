package dev.weigl.livinroom.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class Book extends MediaItem<BookGenre, Author> {

    @NotNull
    private String isbn;

    @PositiveOrZero
    private int pages;

    public Book(String title) {
        super(title);
    }
}
