package rotatingp;
import javax.swing.*;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class ApabetRotaionP extends JPanel {
    private double angle = 0;
    private Timer timer;
    private int direction = -1;  // 1 for clockwise, -1 for anticlockwise
    
    public ApabetRotaionP() {
        setPreferredSize(new Dimension(400, 450));
        setLayout(new BorderLayout());
        
        // Create drawing panel
        JPanel drawPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                
                // Enable anti-aliasing for smooth rendering
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Get center of panel
                int centerX = getWidth() / 2;
                int centerY = getHeight() / 2;
                
                // Save the original transform
                AffineTransform oldTransform = g2d.getTransform();
                
                // Rotate around the center
                g2d.rotate(Math.toRadians(angle), centerX, centerY);
                
                // Draw the letter P
                g2d.setFont(new Font("Arial", Font.BOLD, 150));
                g2d.setColor(new Color(10, 100, 50));
                
                FontMetrics fm = g2d.getFontMetrics();
                int textWidth = fm.stringWidth("P");
                int textHeight = fm.getAscent();
                
                g2d.drawString("P", centerX - textWidth / 2, centerY + textHeight / 2);
                
                // Restore the original transform
                g2d.setTransform(oldTransform);
                
                // Display current angle and direction
                g2d.setFont(new Font("Arial", Font.PLAIN, 16));
                g2d.setColor(Color.BLACK);
                g2d.drawString(String.format("Angle: %.0f°", angle), 10, 30);
                
                String directionText = (direction == 1) ? "Clockwise" : "Anticlockwise";
                g2d.drawString("Direction: " + directionText, 10, 50);
            }
        };
        drawPanel.setBackground(Color.WHITE);
        
        
        // Add panels to main panel
        add(drawPanel, BorderLayout.CENTER);
        
        
        // Timer to update rotation angle
        timer = new Timer(16, e -> {
            angle += (1 * direction);  // Multiply by direction (1 or -1)
            
         /* To Stop at specific angle (e.g., 90 degrees)
            if (angle >= 360 && direction == 1) {  // Stop when going clockwise
                timer.stop();
            } else if (angle <= 360 && direction == -1) {  // Stop when going anticlockwise
                timer.stop();
           }*/
            
            // Keep angle in range 0-360
            if (angle >= 360) {
                angle = 0;
            } else if (angle < 0) {
                angle = 360;
            }
            
            repaint();
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Rotating Letter P - Direction Control");
            ApabetRotaionP panel = new ApabetRotaionP();
            
            frame.add(panel);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}