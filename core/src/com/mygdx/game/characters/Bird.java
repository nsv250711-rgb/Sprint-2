package com.mygdx.game.characters;

import static com.mygdx.game.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {

    int x, y;
    int width, height;

    int speed;
    int jumpHeight;
    final int maxHeightOfJump = 100;
    boolean jump = true;

    int frameCounter;
    Texture[] framesArray;

    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
        frameCounter = 0;

        framesArray = new Texture[]{
                new Texture("birdTiles/birdd.png"),
                new Texture("birdTiles/birdd2.png"),
                new Texture("birdTiles/birdd3.png"),
                new Texture("birdTiles/birdd4.png"),
                new Texture("birdTiles/birdd5.png"),
                new Texture("birdTiles/birdd6.png"),
                new Texture("birdTiles/birdd7.png"),
                new Texture("birdTiles/birdd8.png"),
                new Texture("birdTiles/birdd9.png"),
                new Texture("birdTiles/birdd10.png"),
                new Texture("birdTiles/birdd11.png"),
                new Texture("birdTiles/birdd12.png"),
                new Texture("birdTiles/birdd13.png"),
                new Texture("birdTiles/birdd14.png"),
                new Texture("birdTiles/birdd15.png"),
                new Texture("birdTiles/birdd16.png"),
                new Texture("birdTiles/birdd17.png"),
                new Texture("birdTiles/birdd18.png"),
                new Texture("birdTiles/birdd19.png"),
                new Texture("birdTiles/birdd20.png"),
                new Texture("birdTiles/birdd21.png"),
                new Texture("birdTiles/birdd22.png"),
                new Texture("birdTiles/birdd23.png"),
                new Texture("birdTiles/birdd24.png"),
                new Texture("birdTiles/birdd25.png"),
                new Texture("birdTiles/birdd26.png"),
                new Texture("birdTiles/birdd27.png"),
        };
    }

    public void setY(int y) {
        this.y = y;
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }

    public void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;
        return true;
    }

    public void draw(Batch batch) {
        int frameMultiplier = 10;
        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);
        if (frameCounter++ == framesArray.length * frameMultiplier - 1) frameCounter = 0;
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }

}
