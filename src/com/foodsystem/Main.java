package com.foodsystem;

import com.foodsystem.gui.LoginPage;
import javax.swing.SwingUtilities;

/**
 * Main entry point for the Online Food Ordering System.
 */
public class Main {
    public static void main(String[] args) {
        // Set look and feel to system default for a better UI experience
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // If Nimbus is not available, you can set the GUI to another look and feel
        }

        SwingUtilities.invokeLater(() -> {
            new LoginPage();
        });
    }
}
