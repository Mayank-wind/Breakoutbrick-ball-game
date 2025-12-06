import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import javax.swing.JPanel;
import javax.swing.Timer;
public class Gameplay extends JPanel implements KeyListener, ActionListener {
    private boolean play = false;
    private int score = 0;
    private int totalbricks = 48;
    private Timer timer;
    private int delay = 8;
    private  int level = 1;
    private final int maxlevel = 3;

    private int playerX=310;
    private int ballposX=320;
    private int ballposY=250;
    private int ballXdir=-2;
    private int ballYdir=-2;

    private void nextLevel(){
        play = true;

        ballXdir = (ballXdir >0)?
                ballXdir+1:ballXdir-1;
        ballYdir = (ballYdir>0)?
                ballYdir+1:ballYdir-1;

        ballposX = 320;
        ballposY = 250;
        playerX = 310;

        switch (level) {
            case 2:
                map = new MapGenerator(5,10);
                totalbricks = 50;
                break;
            case 3:
                map = new MapGenerator(6,12);
                totalbricks =72;
                break;
            default:
                map = new MapGenerator(4,12);
                totalbricks = 48;
                break;
        }
        repaint();
    }


    private MapGenerator map;
    // constructor to pass values
    public Gameplay() {
        map = new MapGenerator(4, 12);
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(delay, this);
        timer.start();
    }
    public void paint(Graphics g){
        //background
        g.setColor(Color.black);
        g.fillRect(1,1,692,600);
        g.setColor(Color.white);
        g.setFont(new Font("serif", Font.BOLD,20));
        g.drawString("Level: "+ level, 50, 30);

        //drawing
        map.draw((Graphics2D)g);

        //borders
        g.setColor(Color.yellow);
        g.fillRect(0,0,3,592);
        g.fillRect(0,0,692,3);
        g.fillRect(692,0,3,592);

        //score
        g.setColor(Color.yellow);
        g.setFont(new Font("serif",Font.BOLD,25));
        g.drawString(""+score,590,30);


        //paddle

        g.setColor(Color.green);
        g.fillRect(playerX,550,100,8);

        // the ball
        g.setColor(Color.white);
        g.fillOval(ballposX,ballposY,20,20);

        // when you win game
        if(totalbricks<=0) {
            play = false;
            ballXdir = 0;
            ballYdir = 0;
            g.setColor(Color.red);
            g.setFont(new Font("serif", Font.BOLD, 30));
            g.drawString("you won!", 260, 300);
            g.setColor(Color.red);
            g.setFont(new Font("serif",Font.BOLD,20));
            g.drawString("Press (Enter) to restart the game",230,350);


        }

        // when you lose the game
        if(ballposY > 570){
            play = false;
            ballXdir=0;
            ballYdir=0;
            g.setColor(Color.red);
            g.setFont(new Font("serif",Font.BOLD,30));
            g.drawString("---Game Over---, Score"+score, 250, 300);
            g.setColor(Color.red);
            g.setFont(new Font("serif",Font.BOLD,20));
            g.drawString("Press (Enter) to restart the game",230,350);
        }
        g.dispose();
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    public void keyPressed(KeyEvent e){
        if(e.getKeyCode()== KeyEvent.VK_RIGHT){
            if(playerX>=600){
                playerX =600;
            }
            else {
                moveRight();
            }
        }

        if(e.getKeyCode()== KeyEvent.VK_LEFT){
            if(playerX <10){
                playerX = 10;
            }
            else {
                moveLeft();
            }
        }
        if(e.getKeyCode() == KeyEvent.VK_ENTER){
            if(!play){
                play = true;
                ballposX = 120;
                ballposY = 350;
                ballXdir =-1;
                ballYdir =-2;
                playerX = 310;
                score = 0;
                totalbricks =21;
                map = new MapGenerator(3,7);
                repaint();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    public  void KeyReleased(KeyEvent e){}
    public void KeyTyped(KeyEvent e){}
    public  void moveRight(){
        play = true ;
        playerX +=20;
    }
    public  void moveLeft(){
        play = true ;
        playerX -=20;
    }
    public void actionPerformed(ActionEvent e){
        timer.start();
        if(totalbricks <=0){
            level++;
            if(level>maxlevel){
                play = false;
                ballXdir=0;
                ballYdir=0;
                repaint();
                return;
            }
            nextLevel();
        }
        if(play) {
            if (new Rectangle(ballposX, ballposY, 20, 20).intersects(new Rectangle(playerX, 550, 30, 8))) {
                ballYdir = -ballYdir;
                ballXdir = -2;
            } else if (new Rectangle(ballposX, ballposY, 20, 20).intersects(new Rectangle(playerX + 70, 550, 30, 8))) {
                ballYdir = -ballYdir;
                ballXdir = ballXdir + 1;
            } else if (new Rectangle(ballposX, ballposY, 20, 20).intersects(new Rectangle(playerX + 30, 550, 40, 8))) {
                ballYdir = -ballYdir;
            }
            // ball collision
            A: for(int i = 0; i<map.map.length; i++)
            {
                for(int j =0; j<map.map[0].length; j++)
                {
                    if(map.map[i][j] > 0)
                    {
                        //scores++;
                        int brickX = j * map.brickWidth + 80;
                        int brickY = i * map.brickHeigth + 50;
                        int brickWidth = map.brickWidth;
                        int brickHeight = map.brickHeigth;

                        Rectangle rect = new Rectangle(brickX, brickY, brickWidth, brickHeight);
                        Rectangle ballRect = new Rectangle(ballposX, ballposY, 20, 20);
                        Rectangle brickRect = rect;

                        if(ballRect.intersects(brickRect))
                        {
                            map.setBrickValue(0, i, j);
                            score+=5;
                            totalbricks--;

                            // when ball hit right or left of brick
                            if(ballposX + 19 <= brickRect.x || ballposX + 1 >= brickRect.x + brickRect.width)
                            {
                                ballXdir = -ballXdir;
                            }
                            // when ball hits top or bottom of brick
                            else
                            {
                                ballYdir = -ballYdir;
                            }

                            break A;
                        }
                    }
                }
            }

            ballposX += ballXdir;
            ballposY += ballYdir;

            if(ballposX < 0)
            {
                ballXdir = -ballXdir;
            }
            if(ballposY < 0)
            {
                ballYdir = -ballYdir;
            }
            if(ballposX > 670)
            {
                ballXdir = -ballXdir;
            }

            repaint();
        }
    }
}