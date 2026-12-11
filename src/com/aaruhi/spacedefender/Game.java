// package com.aaruhi.spacedefender; 

// import javax.swing.JFrame;

// public class Game {
//     public static void main(String[] args) {
//         // 1. Create the window
//         JFrame window = new JFrame("Space Defender");
        
//         // 2. Set the size (Width: 600, Height: 500)
//         window.setSize(600, 500);
        
//         // 3. Make the program stop when we click the 'X' button
//         window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
//         // 4. Actually show the window on the screen!
//         window.setVisible(true);
//     }
// }










package com.aaruhi.spacedefender;

import javax.swing.JFrame;

public class Game {
    public static void main(String[] args) {
        // Create the window
        JFrame window = new JFrame("Space Defender");
        
        // Create our game panel (the black area where the game happens)
        GamePanel panel = new GamePanel();
        window.add(panel);
        
        // Set the size
        window.pack();
        
        // Make sure the program stops when we close the window
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Center the window on the screen
        window.setLocationRelativeTo(null);
        
        // Don't let the user resize the window
        window.setResizable(false);
        
        // Show the window!
        window.setVisible(true);
    }
}