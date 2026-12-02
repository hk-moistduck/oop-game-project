package io.github.moistduck.oopgameproject;

import com.badlogic.gdx.Game;

import io.github.moistduck.oopgameproject.assets.GameAssets;
import io.github.moistduck.oopgameproject.screens.GameScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class GdxGame extends Game {

    private GameAssets assets;

    @Override
    public void create() {
        
        assets = new GameAssets();

        setScreen(new GameScreen(assets));
    }

    @Override 
    public void dispose(){

        super.dispose();

        if(assets != null){
            assets.dispose();
        }
    }
}