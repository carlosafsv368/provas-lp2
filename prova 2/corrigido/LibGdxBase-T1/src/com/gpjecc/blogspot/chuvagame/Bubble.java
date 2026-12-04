package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Bubble extends GameObject implements idraw {

    private Sound som;
    private Vector2 bubbleVelocity;

    public Bubble(Texture textura, Rectangle rectangle, Sound som, Vector2 bubbleVelocity) {
        super(textura, rectangle);
        this.som = som;
        this.bubbleVelocity = bubbleVelocity;
    }

    @Override
    public void draw(SpriteBatch batch) {
        batch.draw(textura, rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    @Override
    public void dispose() {
        super.dispose();
        if (som != null) {
            som.dispose();
            som = null;
        }
    }

    @Override
    public void remover() {
        dispose();
    }

    public void mover(Ship ship, int pontos, int vidas) {
        rectangle.x += bubbleVelocity.x * Gdx.graphics.getDeltaTime();
        rectangle.y += bubbleVelocity.y * Gdx.graphics.getDeltaTime();

        if (rectangle.x < 0) {
            rectangle.x = 0;
        } else if (rectangle.x > 800) {
            rectangle.x = 0;
        }

        if (rectangle.y < 0) {
            rectangle.y = 480;
        } else if (rectangle.y > 480) {
            rectangle.y = 0;
        }
    }

    public void setRectangle(float x, float y) {
        rectangle.x = x;
        rectangle.y = y;
    }

    public Sound getSom() {
        return som;
    }
}