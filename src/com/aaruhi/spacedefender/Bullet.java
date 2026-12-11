package com.aaruhi.spacedefender;

import java.awt.Color;
import java.awt.Graphics;

public class Bullet {
    int x, y, width, height, speed;

    // Constructor: Creates a bullet exactly where the ship is
    public Bullet(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.width = 4;
        this.height = 10;
        this.speed = 7; // How fast the bullet flies up
    }

    // Method to move the bullet up
    public void move() {
        y -= speed; 
    }

    // Method to draw the bullet
    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(x, y, width, height);
    }

    // Check if the bullet has gone off the top of the screen
    public boolean isOffScreen() {
        return y < 0;
    }
}