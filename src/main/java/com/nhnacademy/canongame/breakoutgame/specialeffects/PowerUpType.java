package com.nhnacademy.canongame.breakoutgame.specialeffects;

public enum PowerUpType {
    WIDER_PADDLE("W", 10.0),
    MULTI_BALL("M", 0),
    EXTRA_LIFE("+1", 0),
    LASER("L", 10.0),
    SLOW_BALL("S", 15.0),
    STICKY_PADDLE("G", 10.0);

    private final String symbol;
    private final double durationSeconds;

    PowerUpType(String symbol, double durationSeconds){
        this.symbol = symbol;
        this.durationSeconds = durationSeconds;
    }

      public String getSymbol() {return symbol;}

    public double getDurationSeconds() {return durationSeconds;}
}


