package com.shakemaker.service;

public class SeededRandom {
    private long seed;

    public SeededRandom(long seed) {
        this.seed = seed;
    }

    public double next() {
        seed = (seed * 16807) % 2147483647;
        return (seed - 1.0) / 2147483646.0;
    }
}
