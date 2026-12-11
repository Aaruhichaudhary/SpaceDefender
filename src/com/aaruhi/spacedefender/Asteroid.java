package com.aaruhi.spacedefender;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

public class Asteroid {
    int x, y, width, height, speed;

    // Constructor: Creates an asteroid at a random position at the top
    public Asteroid() {
        this.width = 30;
        this.height = 30;
        this.speed = 2; // How fast it falls
        
        // Randomly pick an X position between 0 and 570
        Random rand = new Random();
        this.x = rand.nextInt(600 - width); 
        this.y = 0; // Always starts at the very top
    }

    // Method to make it fall down
    public void move() {
        y += speed;
    }

    // Method to draw it (we'll draw it as a gray circle)
    public void draw(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillOval(x, y, width, height);
    }
}