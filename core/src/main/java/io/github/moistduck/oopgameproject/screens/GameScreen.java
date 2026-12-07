package io.github.moistduck.oopgameproject.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import io.github.moistduck.oopgameproject.GdxGame;
import io.github.moistduck.oopgameproject.assets.GameAssets;
import io.github.moistduck.oopgameproject.systems.GameWorld;
import io.github.moistduck.oopgameproject.ui.HUD;
import io.github.moistduck.oopgameproject.weapons.BasicWeapon;
import io.github.moistduck.oopgameproject.weapons.Weapon;

/** First screen of the application. Displayed after the application is created. */
public class GameScreen implements Screen {
    
    private static final float WORLD_WIDTH = 800f;
    private static final float WORLD_HEIGHT = 600f;

    private final GdxGame game;
    private final GameAssets assets;

    private SpriteBatch batch;
    private FitViewport viewport;

    private GameWorld world;
    private HUD hud;

    public GameScreen(GdxGame game, GameAssets assets){
        this.assets = assets;
        this.game = game;
    }

    @Override 
    public void show(){

        batch = new SpriteBatch();

        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT);

        // create weapon through interface
        Weapon weapon = new BasicWeapon(assets.projectileTexture);

        // create the game world
        world = new GameWorld(
            WORLD_WIDTH, 
            WORLD_HEIGHT, 
            assets.playerRightTexture,
            assets.enemyTexture,
            assets.projectileTexture,
            assets.expTexture,
            weapon
        );

        // create HUD
        hud = new HUD(assets.whitePixel);
    }

    @Override 
    public void render(float deltaTime){
        
        // update gameplay
        if(!world.isGameOver()){
            world.update(deltaTime);
        }

        // clear screen
        ScreenUtils.clear(0.08f, 0.08f, 0.10f, 1f);

        viewport.apply();

        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();

        // draw background
        batch.draw(
            assets.backgroundTexture, 
            0, 0,
            WORLD_WIDTH,
            WORLD_HEIGHT
        );

        // gameworld renders player, enemies, and projectiles
        world.render(batch);

        batch.end();

        // HUD manages its own spritebatch begin/end
        hud.render(
            batch, 
            world.getPlayer(), 
            world.getSurvivalTime()
        );

        // transition after rendering the final gameplay frame
        if(world.isGameOver()){

            game.showGameOver(
                world.getSurvivalTime(),
                world.getPlayer().getLevel()
            );
        }
    }

    @Override 
    public void resize(int width, int height){

        if(width <= 0 || height <= 0){
            return;
        }

        viewport.update(width, height, true);

        hud.resize(width, height);
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {

        if(world != null){
            world.dispose();
        }

        if(hud != null){
            hud.dispose();
        }

        if(batch != null){
            batch.dispose();
        }
    }
}