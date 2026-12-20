package dev.weigl.livinroom.model;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Artist extends Person {
    public Artist(String name) {
        super(name);
    }
}
