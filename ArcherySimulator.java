import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ArcherySimulator extends JPanel implements ActionListener {

    // =====================================================
    // <<< CHANGE THIS >>>
    // Change this value to control where the arrow hits
    //
    // 250 = Bullseye
    // 220 = Above center
    // 280 = Below center
    // 180 = High shot
    // 330 = Low shot
    // =====================================================
    private final int AIM_HEIGHT = 250;

    // <<< CHANGE THIS >>>
    // Arrow speed
    private final int ARROW_SPEED = 8;

    private int arrowX = 100;
    private int arrowY = AIM_HEIGHT;

    private final int targetX = 650;
    private final int targetY = 250;

    private boolean shooting = true;

    private String result = "";

    private Timer timer;

    public ArcherySimulator() {

        setPreferredSize(new Dimension(800, 500));
        setBackground(Color.WHITE);

        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Ground
        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(0, 400, 800, 100);

        // Bow
        g.setColor(Color.BLACK);
        g.drawArc(50, 200, 50, 100, 270, 180);
        g.drawLine(75, 200, 75, 300);

        // Target
        g.setColor(Color.RED);
        g.fillOval(targetX - 60, targetY - 60, 120, 120);

        g.setColor(Color.WHITE);
        g.fillOval(targetX - 45, targetY - 45, 90, 90);

        g.setColor(Color.RED);
        g.fillOval(targetX - 30, targetY - 30, 60, 60);

        g.setColor(Color.WHITE);
        g.fillOval(targetX - 15, targetY - 15, 30, 30);

        g.setColor(Color.YELLOW);
        g.fillOval(targetX - 8, targetY - 8, 16, 16);

        // Arrow shaft
        g.setColor(new Color(139, 69, 19));
        g.fillRect(arrowX, arrowY, 50, 4);

        // Arrow head
        int[] xHead = {arrowX + 50, arrowX + 60, arrowX + 50};
        int[] yHead = {arrowY - 3, arrowY + 2, arrowY + 7};
        g.fillPolygon(xHead, yHead, 3);

        // Arrow feathers
        g.setColor(Color.BLUE);
        g.fillPolygon(
                new int[]{arrowX, arrowX - 10, arrowX},
                new int[]{arrowY + 2, arrowY - 5, arrowY + 10},
                3);

        // Result text
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString(result, 250, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (shooting) {

            arrowX += ARROW_SPEED;

            if (arrowX + 60 >= targetX - 60) {

                shooting = false;

                // Make arrow stick in target
                arrowX = targetX - 75;

                int distance = Math.abs(arrowY - targetY);

                if (distance <= 10) {
                    result = "BULLSEYE!";
                }
                else if (distance <= 25) {
                    result = "GREAT SHOT!";
                }
                else if (distance <= 45) {
                    result = "TARGET HIT!";
                }
                else {
                    result = "OUTER RING!";
                }

                timer.stop();
            }
        }

        repaint();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("2D Archery Simulator");

        frame.add(new ArcherySimulator());

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}