package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import java.awt.Rectangle;

public class Bubble extends GameObject implements idraw {

    private Sound som;
    private Vector2 bubbleVelocity;
	Rectangle shipRectangle;

    public Bubble(Texture textura, Rectangle rectangle, Sound som, Vector2 bubbleVelocity) {
        super(textura, rectangle);
        this.som=som;
		this.bubbleVelocity = bubbleVelocity;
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

    public void mover(Ship ship, int pontos, int vidas){
        //Move e atualiza a bolha.
		rectangle.x += bubbleVelocity.x * Gdx.graphics.getDeltaTime();
		rectangle.y += bubbleVelocity.y * Gdx.graphics.getDeltaTime();
		// Testa a posição da bolha, se ela sair da tela, inverte a direção e
		// reposiciona a bolha
		if (rectangle.x < 0) {
			// bubbleVelocity.x = -bubbleVelocity.x;
			rectangle.x = 0;
		} else if (rectangle.x > 800) {
			// bubbleVelocity.x = -bubbleVelocity.x;
			rectangle.x = 0;
		}
		if (rectangle.y < 0) {
			// bubbleVelocity.y = -bubbleVelocity.y;
			rectangle.y = 480;
		} else if (rectangle.y > 480) {
			// bubbleVelocity.y = -bubbleVelocity.y;
			rectangle.y = 0;
		}
		
    }

	public void setRectangle(float x, float y){
		rectangle.x=x;
		rectangle.y=y;
	}

	public Sound getSom() {
		return som;
	}

    
}
