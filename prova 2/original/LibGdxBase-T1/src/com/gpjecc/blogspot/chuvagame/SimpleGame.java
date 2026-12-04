package com.gpjecc.blogspot.chuvagame;

import java.util.Iterator;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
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
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;
import jdk.swing.interop.DragSourceContextWrapper;

public class SimpleGame extends ApplicationAdapter {

	private Array<idraw> objetosdesenhaveis;
	private Array<Rectangle> enemyRectangles;

	// Game Objetos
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

	private Enemy enemy;

	// Construção da cena
	private Texture fundo;
	private Music spaceMusic;
	private SpriteBatch batch;
	private OrthographicCamera camera;

	private long lastDropTime;

	private int vidas = 3;
	private int pontos = 0;

	private BitmapFont font;

	@Override
	public void create() {
		objetosdesenhaveis = new Array<>();

		font = new BitmapFont();
		font.setColor(Color.LIGHT_GRAY);
		fundo = new Texture(Gdx.files.internal("original/LibGdxBase-T1/assets/space.png"));
		// carrega "música" de fundo
		spaceMusic = Gdx.audio.newMusic(Gdx.files.internal("original/LibGdxBase-T1/assets/space.mp3"));
		// inicia a reprodução da música de fundo imediatamente
		spaceMusic.setLooping(true);
		spaceMusic.play();
		// cria a câmera e o SpriteBatch
		camera = new OrthographicCamera();
		camera.setToOrtho(false, 800, 480);
		batch = new SpriteBatch();
		/** Configura ship -> player */
		criaShip();
		/** Configura bolha */
		criaBubble();
		/** Configura inimigos */
		enemyRectangles = new Array<Rectangle>();
		criaEnemy();
	}

	private void criaShip(){
		shipImage = new Texture(Gdx.files.internal("original/LibGdxBase-T1/assets/ship.png"));
		// cria um Rectangle para representar logicamente o player
		shipRectangle = new Rectangle();

		shipRectangle.x = 800 / 2 - 64 / 2; // centraliza o player horizontalmente
		shipRectangle.y = 100; // o canto inferior esquerdo do player fica 20 pixels acima da borda inferior da
								// tela
		shipRectangle.width = shipImage.getWidth();
		shipRectangle.height = shipImage.getHeight();
		explosionSound = Gdx.audio.newSound(Gdx.files.internal("original/LibGdxBase-T1/assets/explosion.wav"));

		ship = new Ship(shipImage, shipRectangle);
		objetosdesenhaveis.add(ship);
	}

	private void criaBubble(){
		bubbleImage = new Texture(Gdx.files.internal("original/LibGdxBase-T1/assets/bubble.png"));
		lifeSound = Gdx.audio.newSound(Gdx.files.internal("original/LibGdxBase-T1/assets/life.wav"));
		bubbleRectangle = new Rectangle();
		bubbleRectangle.x = 800 / 2 - 64 / 2;
		bubbleRectangle.y = 480 - 64;
		bubbleRectangle.width = 20;
		bubbleRectangle.height = 20;
		bubbleVelocity = new Vector2(200, 100);
		bubble = new Bubble(bubbleImage, bubbleRectangle, lifeSound, bubbleVelocity);
		objetosdesenhaveis.add(bubble);
	}

	private void criaEnemy() {
		enemyImage = new Texture(Gdx.files.internal("original/LibGdxBase-T1/assets/enemy.png"));
		Rectangle enemyRectangle = new Rectangle();
		enemyRectangle.x = MathUtils.random(0, 800 - 64);
		enemyRectangle.y = 480;
		enemyRectangle.width = enemyImage.getWidth();
		enemyRectangle.height = enemyImage.getHeight();
		lastDropTime = TimeUtils.nanoTime();
		enemyRectangles.add(enemyRectangle);
		enemy = new Enemy(enemyImage, enemyRectangle, explosionSound);
		objetosdesenhaveis.add(enemy);
	}


	@Override
	public void render() {
		if (vidas > 0) {
			Gdx.gl.glClearColor(0, 0, 0, 1);
			Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
			// pede para a câmera atualizar suas matrizes.
			camera.update();
			// pede para o SpriteBatch renderizar no
			// sistema de coordenadas especificado pela câmera.
			batch.setProjectionMatrix(camera.combined);
			// começa um novo batch e desenha o player e todos os inimigos			
			batch.begin();

			for (idraw d : objetosdesenhaveis) {
				d.draw(batch);
			}

			font.draw(batch, "Vidas = " + vidas, 680, 470);
			font.draw(batch, "Pontos = " + pontos, 680, 450);

			batch.end();

			// processa a entrada do usuário e atualiza a posição do ship ( player )
			ship.pegaEntradaShip(camera);

			// verifica se precisamos criar um novo inimigo e
			// define uma nova velocidade aleatória para a bolha
			if (TimeUtils.nanoTime() - lastDropTime > 1000000000) {
				criaEnemy();
				bubbleVelocity.x = MathUtils.random(-200, 200);
				bubbleVelocity.y = MathUtils.random(-200, 200);
			}

			// move os inimigos, remove os que estão abaixo da borda inferior
			// da tela ou que atingem o player. No último caso tocamos
			// um efeito sonoro também.
			Iterator<idraw> iter = objetosdesenhaveis.iterator();
			while (iter.hasNext()) {
				idraw d = iter.next();
				if(d instanceof Enemy){
					Rectangle rectInimigo = ((Enemy)d).getRectangle();
					((Enemy) d).setRectangle(rectInimigo.y -= 200 * Gdx.graphics.getDeltaTime());
					if (rectInimigo.y + 64 < 0) {
						iter.remove();
					}
					if (rectInimigo.overlaps(ship.getRectangle())) {
						explosionSound.play();
						vidas--;
						iter.remove();
					}
				}

			}

			bubble.mover(ship, pontos, vidas);
			verificarColisaoBolha();
		} // fim do if (vidas > 0)
		else {
			fimDoJogo();
		}

	}

	private void verificarColisaoBolha(){
		Rectangle rectBubble = bubble.getRectangle();
		if (rectBubble.overlaps(ship.getRectangle())) {
			bubble.getSom().play();
			pontos++;
			if (pontos % 5 == 0) {
				vidas++;
			}
			bubble.setRectangle(rectBubble.x = 800 / 2 - 64 / 2, rectBubble.y = 480 - 64);
		}
	}

	private void fimDoJogo() {
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		GlyphLayout layout = new GlyphLayout(font, "Fim do Jogo!");

		float x = (Gdx.graphics.getWidth() - layout.width) / 2;
		float y = (Gdx.graphics.getHeight() + layout.height) / 2;

		batch.begin();
		// desenha ocupando toda a tela
		batch.draw(fundo, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

		font.draw(batch, layout, x, y);

		batch.end();

	}

	@Override
	public void dispose() {
		// libera todos os recursos nativos
		//julguei necessario a verificação de qual classe o objeto pertence
		//devido ao fato que o remove de gameobject nao atende  remove dos filhos
		//entao, por conta disso, d instanceof GameObject nao foi usado.
		for (idraw d : objetosdesenhaveis) {
			if (d instanceof Ship){
				((Ship) d).remover();
			} else if (d instanceof Bubble){
				((Bubble) d).remover();
			} else if(d instanceof Enemy){
				((Enemy) d).remover();
			}
		}
		font.dispose();
		spaceMusic.dispose();
		fundo.dispose();
		batch.dispose();

		System.out.println("Fim do Jogo!");
	}
}