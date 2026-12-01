package io.github.moistduck.oopgameproject;

import com.badlogic.gdx.Game;

import io.github.moistduck.oopgameproject.screens.FirstScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class GdxGame extends Game {
    @Override
    public void create() {
        setScreen(new FirstScreen());
    }
}