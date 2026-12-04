package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Enemy extends GameObject implements idraw {
    private Sound som;
    private float velocidadeY = 200f;

    public Enemy(Texture textura, Rectangle rectangle, Sound som) {
        super(textura, rectangle);
        this.som = som;
    }

    public void atualizar() {
        rectangle.y -= velocidadeY * Gdx.graphics.getDeltaTime();
    }

    public void tocarSom() {
        if (som != null) {
            som.play();
        }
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

    public void setRectangle(float y) {
        this.rectangle.y = y;
    }
}