import java.awt.*;

public class MapGenerator {
    public int map[][];
    public int brickWidth;
    public int brickHeigth;

    public MapGenerator(int row, int col) {
        map = new int[row][col];
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                map[i][j] = 1;
            }
        }
        brickWidth = 540 / col;
        brickHeigth = 150 / row;

    }
    public int level;
    public MapGenerator(int rows, int cols, int level){
        this.level = level;
        map = new int[rows][cols];
        for (int i = 0; i< rows; i++){
            for (int j=0; j<cols; j++){
                map[i][j] = 1;
            }
        }
        brickWidth = 540 / cols;
        brickHeigth =150 / rows;
    }

    public void draw(Graphics2D g) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                if (map[i][j] > 0) {
                    g.setColor(Color.cyan);
                    g.fillRect(j * brickWidth + 80, i * brickHeigth + 50, brickWidth, brickHeigth);
                }
                //show separate brick,game can still run without it
                g.setStroke(new BasicStroke(3));
                g.setColor(Color.black);
                g.drawRect(j * brickWidth + 80, i * brickHeigth + 50, brickWidth, brickHeigth);
            }
        }
    }


    public void setBrickValue(int value, int row, int col) {
        map[row][col] = value;
    }
}




