package baitaplon_shopthoitrang;

import javax.swing.*;
import javax.swing.UIManager;

public class Baitaplon_shopthoitrang {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new baitaplon_shopthoitrang.MainApplication().setVisible(true);
        });
    }
}
