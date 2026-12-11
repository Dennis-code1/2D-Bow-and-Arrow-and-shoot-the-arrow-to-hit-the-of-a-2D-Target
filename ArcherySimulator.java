import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ArcherySimulator extends JPanel
        implements ActionListener, KeyListener {

    // ====================================================
    // <<< CHANGE THIS >>>
    //
    // true  = Automatic Demonstration Mode( Coding it )
    // false = Keyboard Control Mode
    // =====================================================
    private final boolean AUTO_MODE = true;

    // =====================================================
    // <<< CHANGE THIS >>>
    //
    // Options:
    // "BULLSEYE"
    // "ABOVE"
    // "BELOW"
    // "SHORT"
    //
    // Only used when AUTO_MODE = true
    // =====================================================
    private final String SHOT_TYPE = "BULLSEYE";

    // =====================================================
    // <<< CHANGE THIS >>>
    // Arrow speed
    // =====================================================
    private final int ARROW_SPEED = 8;

    // Target position
    private final int targetX = 650;
    private final int targetY = 250;

    // Arrow always starts in centre of bow
    private final int startX = 100;
    private final int startY = 250;

    private int arrowX = startX;
    private int arrowY = startY;

    private int aimY = 250;
    private int stopX = 575;

    private boolean shooting = false;

    private String result = "";

    private Timer timer;

    public ArcherySimulator() {

        setPreferredSize(new Dimension(800, 500));
        setBackground(Color.WHITE);

        timer = new Timer(20, this);

        addKeyListener(this);
        setFocusable(true);

        if (AUTO_MODE) {

            switch (SHOT_TYPE) {

                case "BULLSEYE":
                    aimY = 250;
                    stopX = 575;
                    break;

                case "ABOVE":
                    aimY = 180;
                    stopX = 575;
                    break;

                case "BELOW":
                    aimY = 320;
                    stopX = 575;
                    break;

                case "SHORT":
                    aimY = 250;
                    stopX = 350;
                    break;
            }

            shooting = true;
            timer.start();
        }
    }

    private void resetShot() {

        arrowX = startX;
        arrowY = startY;

        shooting = false;
        result = "";

        repaint();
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

        // Arrow
        g.setColor(new Color(139, 69, 19));
        g.fillRect(arrowX, arrowY, 50, 4);

        int[] xHead = {arrowX + 50, arrowX + 60, arrowX + 50};
        int[] yHead = {arrowY - 3, arrowY + 2, arrowY + 7};

        g.fillPolygon(xHead, yHead, 3);

        // Feathers
        g.setColor(Color.BLUE);

        g.fillPolygon(
                new int[]{arrowX, arrowX - 10, arrowX},
                new int[]{arrowY + 2, arrowY - 5, arrowY + 10},
                3);

        // Information
        g.setColor(Color.BLACK);

        g.setFont(new Font("Arial",
                Font.BOLD, 20));

        g.drawString("Aim Height: " + aimY, 20, 40);
        g.drawString(result, 280, 40);

        if (!AUTO_MODE) {

            g.drawString(
                    "UP/DOWN = Aim   SPACE = Shoot   R = Reset",
                    120,
                    470);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (shooting) {

            arrowX += ARROW_SPEED;

            if (arrowY < aimY)
                arrowY++;

            else if (arrowY > aimY)
                arrowY--;

            if (arrowX >= stopX) {

                shooting = false;

                timer.stop();

                if (stopX < 500) {

                    result = "DID NOT REACH TARGET!";
                }
                else {

                    int distance =
                            Math.abs(arrowY - targetY);

                    if (distance <= 10)
                        result = "BULLSEYE!";

                    else if (arrowY < targetY)
                        result = "MISSED ABOVE!";

                    else
                        result = "MISSED BELOW!";
                }
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (AUTO_MODE)
            return;

        // Aim Up
        if (e.getKeyCode() == KeyEvent.VK_UP) {

            aimY -= 10;
            repaint();
        }

        // Aim Down
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {

            aimY += 10;
            repaint();
        }

        // Shoot
        if (e.getKeyCode() == KeyEvent.VK_SPACE
                && !shooting) {

            stopX = 575;

            shooting = true;

            timer.start();
        }

        // Reset
        if (e.getKeyCode() == KeyEvent.VK_R) {

            resetShot();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        JFrame frame =
                new JFrame("2D Archery Simulator");

        ArcherySimulator panel =
                new ArcherySimulator();

        frame.add(panel);

        frame.pack();

        frame.setLocationRelativeTo(null);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}
