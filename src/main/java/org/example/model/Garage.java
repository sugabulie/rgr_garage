package org.example.model;

import lombok.Getter;

@Getter
public class Garage {
    private final Light light = new Light();
    private final Gate gate = new Gate();
}
