package io.github.moistduck.oopgameproject.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import io.github.moistduck.oopgameproject.GdxGame;
import io.github.moistduck.oopgameproject.assets.GameAssets;

public class GameOverScreen implements Screen{
    
    private static final float WIDTH = 800f;
    private static final float HEIGHT = 600f;

    private static final float TITLE_SCALE = 3f;
    private static final float FONT_SCALE = 1.3f;

    private final GdxGame game;
    private final GameAssets assets;
    private final float surivalTime;
    private final int finalLevel;

    private SpriteBatch batch;
    private BitmapFont font;
    private GlyphLayout layout;
    private FitViewport viewport;

    public GameOverScreen(
        GdxGame game,
        GameAssets assets,
        float survivalTime,
        int finalLevel
    ){
        this.game = game;
        this.assets = assets;
        this.surivalTime = survivalTime;
        this.finalLevel = finalLevel;
    }

    @Override 
    public void show(){
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.setColor(Color.WHITE);
        layout = new GlyphLayout();
        viewport = new FitViewport(WIDTH, HEIGHT);
    }

    @Override 
    public void render(float delta){

        // restart
        if(Gdx.input.isKeyJustPressed(Input.Keys.R)
            || Gdx.input.isKeyJustPressed(Input.Keys.ENTER)){
            
            game.startGame();

            return;
        }

        // return to menu
        if(Gdx.input.isKeyJustPressed(Input.Keys.M)){

            game.showMenu();

            return;
        }

        ScreenUtils.clear(0.05f, 0.05f, 0.08f, 1f);

        viewport.apply();

        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();

        batch.draw(assets.backgroundTexture, 0, 0, WIDTH, HEIGHT);

        batch.setColor(0f, 0f, 0f, 0.7f);

        batch.draw(assets.whitePixel, 0, 0, WIDTH, HEIGHT);

        batch.setColor(Color.WHITE);

        // title
        font.getData().setScale(TITLE_SCALE);

        drawCentered("GAME OVER", 430f);

        // final stat
        font.getData().setScale(FONT_SCALE);

        int totalSeconds = (int) surivalTime;
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;

        drawCentered(String.format("Survival Time: %02d:%02d", minutes, seconds), 320f);

        drawCentered("Final Level: " + finalLevel, 270f);

        drawCentered("Press R to Restart", 170f);

        drawCentered("Press M to Return to Menu", 125f);

        batch.end();
    }

    private void drawCentered(String text, float y){
        layout.setText(font, text);

        font.draw(batch, layout, (WIDTH - layout.width) / 2f, y);
    }

    @Override 
    public void resize(int width, int height){
        if(width > 0 && height > 0){
            viewport.update(width, height, true);
        }
    }

    @Override
    public void pause() {
            
    }

    @Override
    public void resume() {
        
    }

    @Override
    public void hide() {
        
    }

    @Override
    public void dispose() {
        
        if(batch != null){
            batch.dispose();
        }

        if(font != null){
            font.dispose();
        }
    }

}
