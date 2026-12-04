package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;

public class Ship extends GameObject implements idraw {

    public Ship(Texture textura, Rectangle rectangle) {
        super(textura, rectangle);
    }

    public void pegaEntradaShip(OrthographicCamera camera) {
        if (Gdx.input.isTouched()) {
            Vector3 touchPos = new Vector3();
            touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);
            rectangle.x = touchPos.x - rectangle.width / 2;
            rectangle.y = touchPos.y - rectangle.height / 2;
        }

        if (Gdx.input.isKeyPressed(Keys.LEFT))
            rectangle.x -= 200 * Gdx.graphics.getDeltaTime();
        if (Gdx.input.isKeyPressed(Keys.RIGHT))
            rectangle.x += 200 * Gdx.graphics.getDeltaTime();
        if (Gdx.input.isKeyPressed(Keys.UP))
            rectangle.y += 200 * Gdx.graphics.getDeltaTime();
        if (Gdx.input.isKeyPressed(Keys.DOWN))
            rectangle.y -= 200 * Gdx.graphics.getDeltaTime();

        if (rectangle.x < 0)
            rectangle.x = 0;
        if (rectangle.x > 800 - rectangle.width)
            rectangle.x = 800 - rectangle.width;
        if (rectangle.y < 0)
            rectangle.y = 0;
        if (rectangle.y > 480 - rectangle.height)
            rectangle.y = 480 - rectangle.height;
    }

    @Override
    public void draw(SpriteBatch batch) {
        batch.draw(textura, rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }
}