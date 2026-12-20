package dev.weigl.livinroom.model;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BookGenre extends Genre {
    public BookGenre(String name) {
        super(name);
    }
}
