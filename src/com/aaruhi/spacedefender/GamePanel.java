// package com.aaruhi.spacedefender;

// import java.awt.Color;
// import java.awt.Graphics;
// import javax.swing.JPanel;

// public class GamePanel extends JPanel {
    
//     public GamePanel() {
//         // Set the size of the game area
//         setPreferredSize(new java.awt.Dimension(600, 500));
//         setBackground(Color.BLACK);
//     }
    
//     // This method draws everything on the screen
//     @Override
//     protected void paintComponent(Graphics g) {
//         super.paintComponent(g);
        
//         // Draw a danger line (red line at the bottom)
//         g.setColor(Color.RED);
//         g.drawLine(0, 400, 600, 400);
        
//         // Draw some text
//         g.setColor(Color.WHITE);
//         g.drawString("⚠ DANGER LINE", 10, 390);
//         g.drawString("Score: 0", 10, 30);
//     }
// }   after creating ship.java this was updated!

// package com.aaruhi.spacedefender;

// import java.awt.Color;
// import java.awt.Graphics;
// import java.awt.event.KeyEvent;
// import java.awt.event.KeyListener;
// import javax.swing.JPanel;

// // We add "implements KeyListener" so this panel can listen to keyboard presses
// public class GamePanel extends JPanel implements KeyListener {
    
//     Ship playerShip;
//     int score = 0;

//     public GamePanel() {
//         setPreferredSize(new java.awt.Dimension(600, 500));
//         setBackground(Color.BLACK);
        
//         // Create our ship! (Start it at x=280, y=450)
//         playerShip = new Ship(280, 450);
        
//         // Tell this panel to listen for keyboard events
//         this.addKeyListener(this);
//         this.setFocusable(true); // Important: lets the panel receive keyboard input
//     }
    
//     // This method draws everything on the screen
//     @Override
//     protected void paintComponent(Graphics g) {
//         super.paintComponent(g);
        
//         // 1. Draw the danger line
//         g.setColor(Color.RED);
//         g.drawLine(0, 400, 600, 400);
        
//         // 2. Draw the score
//         g.setColor(Color.WHITE);
//         g.drawString("Score: " + score, 10, 30);
        
//         // 3. Draw our ship!
//         playerShip.draw(g);
//     }

//     // --- KEYBOARD CONTROLS ---

//     // This runs when you PRESS a key down
//     @Override
//     public void keyPressed(KeyEvent e) {
//         int key = e.getKeyCode();
        
//         if (key == KeyEvent.VK_LEFT) {
//             playerShip.moveLeft();
//         } 
//         else if (key == KeyEvent.VK_RIGHT) {
//             playerShip.moveRight(600); // 600 is the width of our panel
//         }
        
//         // Tell the screen to redraw itself so we see the movement!
//         repaint(); 
//     }

//     // These are required by KeyListener, but we don't need them right now
//     @Override
//     public void keyReleased(KeyEvent e) {}
    
//     @Override
//     public void keyTyped(KeyEvent e) {}
// } after creating the bullet class 

// NEW UPDATION 

// package com.aaruhi.spacedefender;

// import java.awt.Color;
// import java.awt.Graphics;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
// import java.awt.event.KeyEvent;
// import java.awt.event.KeyListener;
// import java.util.ArrayList;
// import javax.swing.JPanel;
// import javax.swing.Timer;

// public class GamePanel extends JPanel implements KeyListener, ActionListener {
    
//     Ship playerShip;
//     ArrayList<Bullet> bullets; // A list to hold all our bullets!
//     int score = 0;
//     Timer gameTimer;

//     public GamePanel() {
//         setPreferredSize(new java.awt.Dimension(600, 500));
//         setBackground(Color.BLACK);
        
//         playerShip = new Ship(280, 450);
//         bullets = new ArrayList<>(); // Initialize the empty list
        
//         this.addKeyListener(this);
//         this.setFocusable(true);

//         // Create a Timer that runs every 20 milliseconds (about 50 times a second)
//         // This is our "Game Loop"
//         gameTimer = new Timer(20, this);
//         gameTimer.start();
//     }

//     // This is the Game Loop. It updates everything automatically.
//     @Override
//     public void actionPerformed(ActionEvent e) {
//         updateBullets();
//         repaint(); // Redraw the screen
//     }

//     private void updateBullets() {
//         // Move all bullets
//         for (int i = 0; i < bullets.size(); i++) {
//             bullets.get(i).move();
//         }
        
//         // Remove bullets that have gone off the screen
//         // We loop backwards when removing items from a list!
//         for (int i = bullets.size() - 1; i >= 0; i--) {
//             if (bullets.get(i).isOffScreen()) {
//                 bullets.remove(i);
//             }
//         }
//     }
    
//     @Override
//     protected void paintComponent(Graphics g) {
//         super.paintComponent(g);
        
//         // Draw danger line
//         g.setColor(Color.RED);
//         g.drawLine(0, 400, 600, 400);
        
//         // Draw score
//         g.setColor(Color.WHITE);
//         g.drawString("Score: " + score, 10, 30);
        
//         // Draw ship
//         playerShip.draw(g);

//         // Draw all bullets in our list
//         for (Bullet b : bullets) {
//             b.draw(g);
//         }
//     }

//     @Override
//     public void keyPressed(KeyEvent e) {
//         int key = e.getKeyCode();
        
//         if (key == KeyEvent.VK_LEFT) {
//             playerShip.moveLeft();
//         } 
//         else if (key == KeyEvent.VK_RIGHT) {
//             playerShip.moveRight(600);
//         }
//         else if (key == KeyEvent.VK_SPACE) {
//             // Shoot a bullet! 
//             // We place it at the center-top of the ship
//             int bulletX = playerShip.x + (playerShip.width / 2) - 2;
//             int bulletY = playerShip.y;
//             bullets.add(new Bullet(bulletX, bulletY));
//         }
        
//         repaint(); 
//     }

//     @Override
//     public void keyReleased(KeyEvent e) {}
//     @Override
//     public void keyTyped(KeyEvent e) {}
// } NEW UPDATION AFTER CREATING THE ASTEROID CLASS


package com.aaruhi.spacedefender;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel implements KeyListener, ActionListener {
    
    Ship playerShip;
    ArrayList<Bullet> bullets;
    ArrayList<Asteroid> asteroids; // List to hold all asteroids
    int score = 0;
    Timer gameTimer;
    boolean gameOver = false;
    int frameCount = 0; // To keep track of time for spawning

    public GamePanel() {
        setPreferredSize(new java.awt.Dimension(600, 500));
        setBackground(Color.BLACK);
        
        playerShip = new Ship(280, 450);
        bullets = new ArrayList<>();
        asteroids = new ArrayList<>(); // Initialize the list
        
        this.addKeyListener(this);
        this.setFocusable(true);

        // Game Loop: runs every 20ms
        gameTimer = new Timer(20, this);
        gameTimer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) return; // Stop updating if game is over

        frameCount++;
        
        // Spawn a new asteroid every 60 frames (approx 1 second)
        if (frameCount % 60 == 0) {
            asteroids.add(new Asteroid());
        }

        updateGame();
        repaint(); 
    }

    private void updateGame() {
        // 1. Move Bullets
        for (int i = 0; i < bullets.size(); i++) {
            bullets.get(i).move();
        }
        // Remove off-screen bullets
        for (int i = bullets.size() - 1; i >= 0; i--) {
            if (bullets.get(i).isOffScreen()) bullets.remove(i);
        }

        // 2. Move Asteroids
        for (int i = 0; i < asteroids.size(); i++) {
            asteroids.get(i).move();
        }

        // 3. Check Collisions (Bullet hits Asteroid)
        // We loop backwards so we can safely remove items while looping
        for (int i = bullets.size() - 1; i >= 0; i--) {
            Bullet b = bullets.get(i);
            for (int j = asteroids.size() - 1; j >= 0; j--) {
                Asteroid a = asteroids.get(j);
                
                // Simple collision check (do their boxes overlap?)
                if (b.x < a.x + a.width && b.x + b.width > a.x &&
                    b.y < a.y + a.height && b.y + b.height > a.y) {
                    
                    // HIT! Remove both and add score
                    bullets.remove(i);
                    asteroids.remove(j);
                    score += 10;
                    break; // Stop checking this bullet, it's gone
                }
            }
        }

        // 4. Check Game Over (Asteroid crosses the red line at y=400)
        for (int i = asteroids.size() - 1; i >= 0; i--) {
            if (asteroids.get(i).y > 400) {
                gameOver = true;
                gameTimer.stop(); // Stop the game loop
            }
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Draw danger line
        g.setColor(Color.RED);
        g.drawLine(0, 400, 600, 400);
        
        // Draw score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
        
        // Draw ship
        playerShip.draw(g);

        // Draw bullets
        for (Bullet b : bullets) b.draw(g);

        // Draw asteroids
        for (Asteroid a : asteroids) a.draw(g);

        // Draw Game Over screen
        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 180, 250);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Final Score: " + score, 220, 290);
            g.drawString("Refresh page to restart", 200, 320);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver) return; // Don't move if game is over

        int key = e.getKeyCode();
        
        if (key == KeyEvent.VK_LEFT) playerShip.moveLeft();
        else if (key == KeyEvent.VK_RIGHT) playerShip.moveRight(600);
        else if (key == KeyEvent.VK_SPACE) {
            int bulletX = playerShip.x + (playerShip.width / 2) - 2;
            int bulletY = playerShip.y;
            bullets.add(new Bullet(bulletX, bulletY));
        }
        
        repaint(); 
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}
}