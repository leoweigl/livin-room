package dev.weigl.livinroom.model;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Director extends Person {
    public Director(String name) {
        super(name);
    }
}
