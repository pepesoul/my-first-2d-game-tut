package main;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Dimension;

// implements Runnable - key to use Thread
public class GamePanel extends JPanel implements Runnable{
    
    //SCREEN SETTINGS
    final int orinalTileSize = 16; //16x16 tile
    final int scale = 3; 

    final int tileSize = orinalTileSize * scale; //48x48 tile

    //4x3 screen(768x576)
    final int maxScreenCol = 16; //verticale
    final int maxScreenRow = 12; //horizontal
    final int sreenWidth = tileSize * maxScreenCol; //768 pixel
    final int screenHeight = tileSize * maxScreenRow; //576 pixel

    Thread gameThread; //gameloop

    public GamePanel(){
        this.setPreferredSize(new Dimension(sreenWidth,screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
    }
    
    public void startGamePanel(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void run(){
        
    }
    
}
