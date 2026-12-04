package com.gpjecc.blogspot.chuvagame;

import java.util.Iterator;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;

public class SimpleGame extends ApplicationAdapter {

    private Array<idraw> objetosdesenhaveis;
    private Array<GameObject> gameObjects;

    private Texture enemyImage;
    private Ship ship;

    private Texture shipImage;
    private Rectangle shipRectangle;
    private Sound explosionSound;

    private Bubble bubble;
    private Texture bubbleImage;
    private Rectangle bubbleRectangle;
    private Vector2 bubbleVelocity;
    private Sound lifeSound;

    private Texture fundo;
    private Music spaceMusic;
    private SpriteBatch batch;
    private OrthographicCamera camera;

    private long lastDropTime;

    private int vidas = 3;
    private int pontos = 0;

    private BitmapFont font;

    private float tempoSemColidirBolha = 0f;
    @Override
    public void create() {
        objetosdesenhaveis = new Array<>();
        gameObjects = new Array<>();

        font = new BitmapFont();
        font.setColor(Color.LIGHT_GRAY);
        fundo = new Texture(Gdx.files.internal("corrigido/LibGdxBase-T1/assets/space.png"));

        spaceMusic = Gdx.audio.newMusic(Gdx.files.internal("corrigido/LibGdxBase-T1/assets/space.mp3"));
        spaceMusic.setLooping(true);
        spaceMusic.play();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        batch = new SpriteBatch();

        criaShip();
        criaBubble();
        criaEnemy();
    }

    private void criaShip() {
        shipImage = new Texture(Gdx.files.internal("corrigido/LibGdxBase-T1/assets/ship.png"));
        shipRectangle = new Rectangle();
        shipRectangle.x = 800 / 2 - 64 / 2;
        shipRectangle.y = 100;
        shipRectangle.width = shipImage.getWidth();
        shipRectangle.height = shipImage.getHeight();
        explosionSound = Gdx.audio.newSound(Gdx.files.internal("corrigido/LibGdxBase-T1/assets/explosion.wav"));

        ship = new Ship(shipImage, shipRectangle);
        objetosdesenhaveis.add(ship);
        gameObjects.add(ship);
    }

    private void criaBubble() {
        bubbleImage = new Texture(Gdx.files.internal("corrigido/LibGdxBase-T1/assets/bubble.png"));
        lifeSound = Gdx.audio.newSound(Gdx.files.internal("corrigido/LibGdxBase-T1/assets/life.wav"));
        bubbleRectangle = new Rectangle();
        bubbleRectangle.x = 800 / 2 - 64 / 2;
        bubbleRectangle.y = 480 - 64;
        bubbleRectangle.width = 20;
        bubbleRectangle.height = 20;
        bubbleVelocity = new Vector2(200, 100);

        bubble = new Bubble(bubbleImage, bubbleRectangle, lifeSound, bubbleVelocity);
        objetosdesenhaveis.add(bubble);
        gameObjects.add(bubble);
    }

    private void criaEnemy() {
        if (enemyImage == null) {
            enemyImage = new Texture(Gdx.files.internal("corrigido/LibGdxBase-T1/assets/enemy.png"));
        }
        Rectangle enemyRectangle = new Rectangle();
        enemyRectangle.x = MathUtils.random(0, 800 - 64);
        enemyRectangle.y = 480;
        enemyRectangle.width = enemyImage.getWidth();
        enemyRectangle.height = enemyImage.getHeight();
        lastDropTime = TimeUtils.nanoTime();

        Enemy enemy = new Enemy(enemyImage, enemyRectangle, explosionSound);
        objetosdesenhaveis.add(enemy);
        gameObjects.add(enemy);
    }

    @Override
    public void render() {
        if (vidas > 0) {
            Gdx.gl.glClearColor(0, 0, 0, 1);
            Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

            camera.update();
            batch.setProjectionMatrix(camera.combined);

            batch.begin();
            for (idraw d : objetosdesenhaveis) {
                d.draw(batch);
            }
            font.draw(batch, "Vidas = " + vidas, 680, 470);
            font.draw(batch, "Pontos = " + pontos, 680, 450);
            batch.end();

            ship.pegaEntradaShip(camera);

            if (TimeUtils.nanoTime() - lastDropTime > 1000000000) {
                criaEnemy();
                bubbleVelocity.x = MathUtils.random(-200, 200);
                bubbleVelocity.y = MathUtils.random(-200, 200);
            }

            Iterator<idraw> iter = objetosdesenhaveis.iterator();
            while (iter.hasNext()) {
                idraw d = iter.next();
                if (d instanceof Enemy) {
                    Enemy inimigo = (Enemy) d;
                    inimigo.atualizar();
                    Rectangle rectInimigo = inimigo.getRectangle();

                    if (rectInimigo.y + 64 < 0) {
                        gameObjects.removeValue(inimigo, true);
                        iter.remove();
                    } else if (rectInimigo.overlaps(ship.getRectangle())) {
                        inimigo.tocarSom();
                        vidas--;
                        gameObjects.removeValue(inimigo, true);
                        iter.remove();
                    }
                }
            }

            bubble.mover(ship, pontos, vidas);
            verificarColisaoBolha();
            if (tempoSemColidirBolha > 0f) {
                tempoSemColidirBolha -= Gdx.graphics.getDeltaTime();
            }
        } else {
            fimDoJogo();
        }
    }

    private void verificarColisaoBolha() {
        if (tempoSemColidirBolha > 0f) {
            return;
        }

        Rectangle rectBubble = bubble.getRectangle();
        if (rectBubble.overlaps(ship.getRectangle())) {
            bubble.getSom().play();
            pontos++;
            if (pontos % 5 == 0) {
                vidas++;
            }
            bubble.setRectangle(800 / 2 - 64 / 2, 480 - 64);
            tempoSemColidirBolha = 0.25f;
        }
    }

    private void fimDoJogo() {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        GlyphLayout layout = new GlyphLayout(font, "Fim do Jogo!");
        float x = (Gdx.graphics.getWidth() - layout.width) / 2;
        float y = (Gdx.graphics.getHeight() + layout.height) / 2;

        batch.begin();
        batch.draw(fundo, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        font.draw(batch, layout, x, y);
        batch.end();
    }

    public void remover(GameObject objeto) {
        if (objeto != null) {
            objeto.remover();
        }
    }

    @Override
    public void dispose() {
        for (GameObject obj : gameObjects) {
            remover(obj);
        }
        gameObjects.clear();
        objetosdesenhaveis.clear();

        if (font != null) font.dispose();
        if (spaceMusic != null) spaceMusic.dispose();
        if (fundo != null) fundo.dispose();
        if (batch != null) batch.dispose();

        System.out.println("Fim do Jogo!");
    }
}