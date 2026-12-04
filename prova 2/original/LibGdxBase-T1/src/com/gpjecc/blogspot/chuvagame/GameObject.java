package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public abstract class GameObject {
    protected Texture textura;
    protected Rectangle rectangle;
    
    public GameObject(Texture textura, Rectangle rectangle) {
        this.textura = textura;
        this.rectangle = rectangle;
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public void setRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }

    public void remover(){
        textura.dispose();
    }
}
