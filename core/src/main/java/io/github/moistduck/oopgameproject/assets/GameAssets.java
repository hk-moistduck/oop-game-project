package io.github.moistduck.oopgameproject.assets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;

public class GameAssets {
    public final Texture playerTexture;
    public final Texture enemyTexture;
    public final Texture projectileTexture;
    public final Texture backgroundTexture;
    public final Texture whitePixel;
    public final Texture expTexture;

    public GameAssets(){
        playerTexture = new Texture(Gdx.files.internal("sprites/player/player_idle.png"));
        enemyTexture = new Texture(Gdx.files.internal("sprites/enemies/skeleton_1.png"));
        projectileTexture = new Texture(Gdx.files.internal("sprites/projectiles/projectile_blue.png"));
        backgroundTexture = new Texture(Gdx.files.internal("tiles/arena_background.png"));
        expTexture = new Texture(Gdx.files.internal("assets/sprites/experience/projectile_purple.png"));
        whitePixel = createWhitePixel();
    }

    private Texture createWhitePixel(){
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);

        pixmap.setColor(Color.WHITE);
        pixmap.fill();

        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        return texture;
    }

    public void dispose(){
        playerTexture.dispose();
        enemyTexture.dispose();
        projectileTexture.dispose();
        backgroundTexture.dispose();
        expTexture.dispose();
        whitePixel.dispose();
    }
}
