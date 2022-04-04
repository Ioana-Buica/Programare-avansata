package com.example.demo1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class DrawingPanel extends JPanel  {
    private final MainFrame frame;
    int rows, cols;
    int canvasWidth = 400, canvasHeight = 400;
    int boardWidth, boardHeight;
    int cellWidth, cellHeight;
    int padX, padY;
    int stoneSize = 20;

    public DrawingPanel(MainFrame frame) {
        this.frame = frame;
        init(frame.configPanel.getRows(), frame.configPanel.getCols());
    }

    final void init(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.padX = stoneSize + 10;
        this.padY = stoneSize + 10;
        this.cellWidth = (canvasWidth - 2 * padX) / (cols - 1);
        this.cellHeight = (canvasHeight - 2 * padY) / (rows - 1);
        this.boardWidth = (cols - 1) * cellWidth;
        this.boardHeight = (rows - 1) * cellHeight;
        setPreferredSize(new Dimension(canvasWidth, canvasHeight));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, canvasWidth, canvasHeight);
        paintGrid(g);
        paintSticks(g);
        paintStones(g);
    }

    private void paintGrid(Graphics2D g) {
        Random rand = new Random();
        int int_random;

        g.setColor(Color.DARK_GRAY);
        //horizontal lines
        for (int row = 0; row < rows; row++) {
            int x1 = padX;
            int y1 = padY + row * cellHeight;
            int x2 = padX + boardWidth;
            int y2 = y1;
            g.drawLine(x1, y1, x2, y2);
        }
        //vertical lines
        for (int col = 0; col < cols; col++) {
            int y1 = padY;
            int x1 = padX + col * cellWidth;
            int y2 = padY + boardHeight;
            int x2 = x1;
            g.drawLine(x1, y1, x2, y2);
        }

        //intersections
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = padX + col * cellWidth;
                int y = padY + row * cellHeight;
                g.setColor(Color.LIGHT_GRAY);
                g.drawOval(x - stoneSize / 2, y - stoneSize / 2, stoneSize, stoneSize);
            }
        }
    }
    private void paintSticks(Graphics2D g){
        Random rand = new Random(); //instance of random class
        int int_random;

        g.setColor(Color.BLACK);
        Stroke stroke = new BasicStroke(2f);
        g.setStroke(stroke);

        //horizontal strokes
        for (int row = 0; row < rows ; row++) {
            for (int col = 0; col < cols - 1; col++) {
                int x1 = padX + cellWidth * col;
                int x2 = x1 + cellWidth;
                int y1 = padY + cellHeight * row;
                int y2 = y1;

                int_random = rand.nextInt(2);
                if (int_random == 1) {
                    g.drawLine(x1, y1, x2, y2);
                }
            }
        }

        //vertical strokes
        for (int col = 0; col < cols ; col++) {
            for (int row = 0; row < rows - 1 ; row++) {

                int x1 = padX + cellWidth * col;
                int x2 = x1;

                int y1 = padY + cellHeight * row;
                int y2 = y1 + cellHeight;

                int_random = rand.nextInt(2);
                if(int_random == 1){
                    g.drawLine(x1,y1,x2,y2);
                }
            }
        }

    }
    private void paintStones(Graphics2D g){
        frame.canvas.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                System.out.println(e.getX() + "," + e.getY());

                //System.out.println(padX + " " + padY);
                //System.out.println(cellWidth + " " + cellHeight);

                int x = ((e.getX() - padX)/cellWidth);
                int y = ((e.getY() - padY)/cellHeight);

                if( (e.getX() % cellWidth) >= (cellWidth / 2)){
                    x++;
                }

                Graphics g = getGraphics();
                g.setColor(Color.RED);
                //g.fillOval((padX + x * cellWidth) - stoneSize / 2,(padY + x * cellHeight) - stoneSize / 2  , stoneSize, stoneSize);
                //g.fillOval(padX + x * cellWidth,padY + y * cellHeight,stoneSize,stoneSize);
                g.fillOval(e.getX(),e.getY(),stoneSize,stoneSize);
                frame.setVisible(true);
            }
        });
    }
}
