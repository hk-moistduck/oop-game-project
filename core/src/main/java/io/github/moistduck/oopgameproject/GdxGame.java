package io.github.moistduck.oopgameproject;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;

import io.github.moistduck.oopgameproject.assets.GameAssets;
import io.github.moistduck.oopgameproject.screens.GameOverScreen;
import io.github.moistduck.oopgameproject.screens.GameScreen;
import io.github.moistduck.oopgameproject.screens.MenuScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class GdxGame extends Game {

    private GameAssets assets;

    @Override
    public void create() {
        
        assets = new GameAssets();
        assets.backgroundMusic.play();

        showMenu();
    }

    public void startGame(){

        changeScreen(new GameScreen(this, assets));
    }

    public void showMenu(){
        changeScreen(new MenuScreen(this, assets));
    }

    public void showGameOver(float survivalTime, int finalLevel){
        changeScreen(new GameOverScreen(this, assets, survivalTime, finalLevel));
    }

    private void changeScreen(Screen newScreen){

        Screen previousScreen = getScreen();

        // show new screen
        setScreen(newScreen);

        // Dispose previous screen
        if(previousScreen != null){
            previousScreen.dispose();
        }
    }

    @Override 
    public void dispose(){

        Screen currentScreen = getScreen();

        // Game.dispose() calls hide() on the current screen
        super.dispose();

        // dispose current screen explicitly
        if(currentScreen != null){
            currentScreen.dispose();
        }

        // shared assets are disposed last
        if(assets != null){
            assets.dispose();
        }
    }
}