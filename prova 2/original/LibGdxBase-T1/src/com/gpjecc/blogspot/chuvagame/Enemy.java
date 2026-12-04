package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Enemy extends GameObject implements idraw{
    private Sound som;

    public Enemy(Texture textura, Rectangle rectangle, Sound som) {
        super(textura, rectangle);
        this.som=som;
    }
    
    @Override
    public void draw(SpriteBatch batch){
        batch.draw(textura, rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    @Override
    public void remover() {
        super.remover();
        som.dispose();
    }

    public void setRectangle(float y) {
        this.rectangle.y = y;
    }

    
    
}
