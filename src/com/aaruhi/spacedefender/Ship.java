package com.aaruhi.spacedefender;

import java.awt.Color;
import java.awt.Graphics;

public class Ship {
    // Variables to track where the ship is and how big it is
    int x, y, width, height;
    int speed = 10; // How fast the ship moves

    // Constructor: This runs when we create a new Ship
    public Ship(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.width = 40;
        this.height = 30;
    }

    // Method to move left
    public void moveLeft() {
        if (x - speed >= 0) { // Don't go off the left edge of the screen
            x -= speed;
        }
    }

    // Method to move right
    public void moveRight(int panelWidth) {
        if (x + speed + width <= panelWidth) { // Don't go off the right edge
            x += speed;
        }
    }

    // Method to draw the ship on the screen
    public void draw(Graphics g) {
        g.setColor(Color.CYAN); // Make the ship cyan/blue
        
        // Draw a simple triangle shape for the ship
        int[] xPoints = {x + width / 2, x, x + width};
        int[] yPoints = {y, y + height, y + height};
        g.fillPolygon(xPoints, yPoints, 3);
    }
}