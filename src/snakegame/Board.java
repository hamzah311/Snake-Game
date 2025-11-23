// package snakegame;

// import java.awt.Color;
// import java.awt.Dimension;
// import java.awt.Font;
// import java.awt.FontMetrics;

// import java.awt.Graphics;
// import java.awt.Graphics2D;
// import java.awt.RenderingHints;
// import java.awt.Toolkit;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
// import java.awt.event.KeyAdapter;
// import java.awt.event.KeyEvent;
// import javax.swing.JPanel;
// import javax.swing.Timer;

// public class Board extends JPanel implements ActionListener {

//     private final int B_WIDTH = 600;
//     private final int B_HEIGHT = 600;
//     private final int DOT_SIZE = 20; // Increased size for better visuals
//     private final int ALL_DOTS = (B_WIDTH * B_HEIGHT) / (DOT_SIZE * DOT_SIZE);
//     private final int DELAY = 75;

//     private final int x[] = new int[ALL_DOTS];
//     private final int y[] = new int[ALL_DOTS];

//     private int dots;
//     private int apple_x;
//     private int apple_y;
//     private int score = 0;

//     private boolean leftDirection = false;
//     private boolean rightDirection = true;
//     private boolean upDirection = false;
//     private boolean downDirection = false;
//     private boolean inGame = true;

//     private Timer timer;

//     public Board() {
//         initBoard();
//     }

//     private void initBoard() {
//         addKeyListener(new TAdapter());
//         setBackground(Color.black);
//         setFocusable(true);
//         setPreferredSize(new Dimension(B_WIDTH, B_HEIGHT));
//         initGame();
//         // ensure the panel has focus to receive key events
//         requestFocusInWindow();
//     }

//     private void initGame() {
//         dots = 3;
//         score = 0;
//         for (int i = 0; i < dots; i++) {
//             x[i] = 100 - i * DOT_SIZE;
//             y[i] = 100;
//         }
//         locateApple();

//         if (timer != null) {
//             timer.stop();
//         }
//         timer = new Timer(DELAY, this);
//         timer.start();
//     }

//     @Override
//     public void paintComponent(Graphics g) {
//         super.paintComponent(g);
//         doDrawing(g);
//     }

//     private void doDrawing(Graphics g) {
//         Graphics2D g2d = (Graphics2D) g;

//         // Enable antialiasing for smooth shapes and text
//         g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//         g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

//         // Draw Gradient Background
//         drawBackground(g2d);

//         if (inGame) {
//             drawApple(g2d);
//             drawSnake(g2d);
//             drawScore(g2d);
//             Toolkit.getDefaultToolkit().sync();
//         } else {
//             gameOver(g2d);
//         }
//     }

//     private void drawBackground(Graphics2D g2d) {
//         // Radial gradient from dark gray to black
//         // Center point roughly in the middle
//         float[] dist = { 0.0f, 1.0f };
//         Color[] colors = { new Color(40, 40, 40), Color.BLACK };
//         java.awt.RadialGradientPaint p = new java.awt.RadialGradientPaint(
//                 B_WIDTH / 2, B_HEIGHT / 2, B_WIDTH, dist, colors);
//         g2d.setPaint(p);
//         g2d.fillRect(0, 0, B_WIDTH, B_HEIGHT);

//         // Optional: Draw a subtle grid
//         g2d.setColor(new Color(255, 255, 255, 10)); // Very faint white
//         for (int i = 0; i <= B_WIDTH; i += DOT_SIZE) {
//             g2d.drawLine(i, 0, i, B_HEIGHT);
//         }
//         for (int i = 0; i <= B_HEIGHT; i += DOT_SIZE) {
//             g2d.drawLine(0, i, B_WIDTH, i);
//         }
//     }

//     private void drawApple(Graphics2D g2d) {
//         // Apple glow
//         g2d.setColor(new Color(255, 50, 50, 100));
//         g2d.fillOval(apple_x - 2, apple_y - 2, DOT_SIZE + 4, DOT_SIZE + 4);

//         // Apple body
//         g2d.setColor(Color.RED);
//         g2d.fillOval(apple_x, apple_y, DOT_SIZE, DOT_SIZE);

//         // Apple shine
//         g2d.setColor(Color.WHITE);
//         g2d.fillOval(apple_x + 4, apple_y + 4, 4, 4);
//     }

//     private void drawSnake(Graphics2D g2d) {
//         for (int i = 0; i < dots; i++) {
//             if (i == 0) {
//                 // Head
//                 g2d.setColor(Color.CYAN);
//                 g2d.fillRoundRect(x[i], y[i], DOT_SIZE, DOT_SIZE, 10, 10);

//                 // Eyes
//                 g2d.setColor(Color.BLACK);
//                 // Simple logic to place eyes based on direction could go here,
//                 // but for now just generic eyes
//                 g2d.fillOval(x[i] + 4, y[i] + 4, 4, 4);
//                 g2d.fillOval(x[i] + 12, y[i] + 4, 4, 4);
//             } else {
//                 // Body
//                 g2d.setColor(new Color(0, 255, 150)); // Neon Green
//                 g2d.fillRoundRect(x[i], y[i], DOT_SIZE, DOT_SIZE, 8, 8);
//             }
//         }
//     }

//     private void drawScore(Graphics2D g2d) {
//         String scoreText = "Score: " + score;
//         Font font = new Font("Verdana", Font.BOLD, 14);
//         g2d.setFont(font);
//         g2d.setColor(new Color(255, 255, 255, 150));
//         g2d.drawString(scoreText, B_WIDTH - 100, 30);
//     }

//     private void gameOver(Graphics2D g2d) {
//         // Dark overlay
//         g2d.setColor(new Color(0, 0, 0, 150));
//         g2d.fillRect(0, 0, B_WIDTH, B_HEIGHT);

//         String msg = "Game Over";
//         String scoreMsg = "Final Score: " + score;
//         String msg2 = "Press ENTER to Restart";

//         Font big = new Font("Verdana", Font.BOLD, 40);
//         Font medium = new Font("Verdana", Font.BOLD, 20);
//         Font small = new Font("Verdana", Font.PLAIN, 14);

//         FontMetrics fmBig = getFontMetrics(big);
//         FontMetrics fmMedium = getFontMetrics(medium);
//         FontMetrics fmSmall = getFontMetrics(small);

//         // Draw "Game Over"
//         g2d.setColor(Color.WHITE);
//         g2d.setFont(big);
//         g2d.drawString(msg, (B_WIDTH - fmBig.stringWidth(msg)) / 2, B_HEIGHT / 2 - 50);

//         // Draw Score
//         g2d.setColor(Color.CYAN);
//         g2d.setFont(medium);
//         g2d.drawString(scoreMsg, (B_WIDTH - fmMedium.stringWidth(scoreMsg)) / 2, B_HEIGHT / 2);

//         // Draw Restart
//         g2d.setColor(Color.LIGHT_GRAY);
//         g2d.setFont(small);
//         g2d.drawString(msg2, (B_WIDTH - fmSmall.stringWidth(msg2)) / 2, B_HEIGHT / 2 + 50);
//     }

//     private void checkApple() {
//         if (x[0] == apple_x && y[0] == apple_y) {
//             dots++;
//             score += 10;
//             locateApple();
//         }
//     }

//     private void move() {
//         for (int i = dots; i > 0; i--) {
//             x[i] = x[i - 1];
//             y[i] = y[i - 1];
//         }
//         if (leftDirection)
//             x[0] -= DOT_SIZE;
//         if (rightDirection)
//             x[0] += DOT_SIZE;
//         if (upDirection)
//             y[0] -= DOT_SIZE;
//         if (downDirection)
//             y[0] += DOT_SIZE;
//     }

//     private void checkCollision() {
//         for (int i = dots; i > 3; i--) {
//             if (x[0] == x[i] && y[0] == y[i])
//                 inGame = false;
//         }
//         if (y[0] >= B_HEIGHT || y[0] < 0 || x[0] >= B_WIDTH || x[0] < 0)
//             inGame = false;
//         if (!inGame)
//             timer.stop();
//     }

//     private void locateApple() {
//         int randPosX = (B_WIDTH / DOT_SIZE);
//         int randPosY = (B_HEIGHT / DOT_SIZE);
//         int r = (int) (Math.random() * randPosX);
//         apple_x = r * DOT_SIZE;
//         r = (int) (Math.random() * randPosY);
//         apple_y = r * DOT_SIZE;
//     }

//     @Override
//     public void actionPerformed(ActionEvent e) {
//         if (inGame) {
//             checkApple();
//             checkCollision();
//             move();
//         }
//         repaint();
//     }

//     private class TAdapter extends KeyAdapter {
//         @Override
//         public void keyPressed(KeyEvent e) {
//             int key = e.getKeyCode();
//             if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
//                 leftDirection = true;
//                 upDirection = false;
//                 downDirection = false;
//             }
//             if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
//                 rightDirection = true;
//                 upDirection = false;
//                 downDirection = false;
//             }
//             if ((key == KeyEvent.VK_UP) && (!downDirection)) {
//                 upDirection = true;
//                 rightDirection = false;
//                 leftDirection = false;
//             }
//             if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
//                 downDirection = true;
//                 rightDirection = false;
//                 leftDirection = false;
//             }
//             if (key == KeyEvent.VK_ENTER && !inGame) {
//                 inGame = true;
//                 initGame();
//                 requestFocusInWindow(); // regain focus after restart
//             }
//         }
//     }
// }
package snakegame;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Board extends JPanel implements ActionListener {
    private static final int B_SIZE = 600;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = (B_SIZE * B_SIZE) / (DOT_SIZE * DOT_SIZE);
    private static final int DELAY = 75;

    private final int[] x = new int[ALL_DOTS];
    private final int[] y = new int[ALL_DOTS];

    private int dots;
    private int appleX;
    private int appleY;
    private int score;

    private boolean left, right, up, down, inGame;
    private Timer timer;

    public Board() {
        setPreferredSize(new Dimension(B_SIZE, B_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyHandler());
        startGame();
    }

    private void startGame() {
        dots = 3;
        score = 0;
        left = up = down = false;
        right = true;
        inGame = true;

        // initial snake position
        for (int i = 0; i < dots; i++) {
            x[i] = 100 - i * DOT_SIZE;
            y[i] = 100;
        }

        locateApple();

        if (timer != null) timer.stop();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw((Graphics2D) g);
    }

    private void draw(Graphics2D g2d) {
        // simple background + border
        g2d.setColor(new Color(30, 30, 30));
        g2d.fillRect(0, 0, B_SIZE, B_SIZE);
        g2d.setColor(Color.DARK_GRAY);
        g2d.drawRect(0, 0, B_SIZE - 1, B_SIZE - 1);

        if (inGame) {
            // draw apple
            g2d.setColor(Color.RED);
            g2d.fillOval(appleX, appleY, DOT_SIZE, DOT_SIZE);

            // draw snake
            for (int i = 0; i < dots; i++) {
                if (i == 0) {
                    g2d.setColor(Color.green.darker());
                    g2d.fillRoundRect(x[i], y[i], DOT_SIZE, DOT_SIZE, 10, 10);
                    // eyes
                    g2d.setColor(Color.BLACK);
                    g2d.fillOval(x[i] + 4, y[i] + 5, 3, 3);
                    g2d.fillOval(x[i] + DOT_SIZE - 8, y[i] + 5, 3, 3);
                } else {
                    g2d.setColor(new Color(0, 200, 140));
                    g2d.fillRoundRect(x[i], y[i], DOT_SIZE, DOT_SIZE, 8, 8);
                }
            }

            // score
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Verdana", Font.BOLD, 14));
            g2d.drawString("Score: " + score, B_SIZE - 110, 25);
        } else {
            // game over screen
            g2d.setColor(new Color(0, 0, 0, 180));
            g2d.fillRect(0, 0, B_SIZE, B_SIZE);

            g2d.setColor(Color.WHITE);
            Font f1 = new Font("Verdana", Font.BOLD, 36);
            Font f2 = new Font("Verdana", Font.PLAIN, 18);
            g2d.setFont(f1);
            drawCenteredString(g2d, "Game Over", f1, B_SIZE, B_SIZE / 2 - 20);
            g2d.setFont(f2);
            drawCenteredString(g2d, "Final Score: " + score, f2, B_SIZE, B_SIZE / 2 + 10);
            drawCenteredString(g2d, "Press ENTER to Restart", f2, B_SIZE, B_SIZE / 2 + 40);
        }
    }

    private void drawCenteredString(Graphics2D g, String text, Font font, int width, int yPos) {
        FontMetrics fm = g.getFontMetrics(font);
        int x = (width - fm.stringWidth(text)) / 2;
        g.drawString(text, x, yPos);
    }

    private void checkApple() {
        if (x[0] == appleX && y[0] == appleY) {
            dots++;
            score += 10;
            locateApple();
        }
    }

    private void move() {
        for (int i = dots; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }
        if (left) x[0] -= DOT_SIZE;
        if (right) x[0] += DOT_SIZE;
        if (up) y[0] -= DOT_SIZE;
        if (down) y[0] += DOT_SIZE;
    }

    private void checkCollision() {
        // self collision
        for (int i = dots; i > 3; i--) {
            if (x[0] == x[i] && y[0] == y[i]) {
                inGame = false;
                break;
            }
        }
        // wall collision
        if (x[0] < 0 || x[0] >= B_SIZE || y[0] < 0 || y[0] >= B_SIZE) {
            inGame = false;
        }
        if (!inGame && timer != null) timer.stop();
    }

    private void locateApple() {
        int cols = B_SIZE / DOT_SIZE;
        int rows = B_SIZE / DOT_SIZE;
        appleX = (int) (Math.random() * cols) * DOT_SIZE;
        appleY = (int) (Math.random() * rows) * DOT_SIZE;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkApple();
            checkCollision();
            move();
        }
        repaint();
    }

    private class KeyHandler extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int k = e.getKeyCode();
            if (k == KeyEvent.VK_LEFT && !right) {
                left = true; up = down = false;
            } else if (k == KeyEvent.VK_RIGHT && !left) {
                right = true; up = down = false;
            } else if (k == KeyEvent.VK_UP && !down) {
                up = true; left = right = false;
            } else if (k == KeyEvent.VK_DOWN && !up) {
                down = true; left = right = false;
            } else if (k == KeyEvent.VK_ENTER && !inGame) {
                startGame();
            }
        }
    }
}