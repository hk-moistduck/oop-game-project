package io.github.moistduck.oopgameproject.assets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;

public class GameAssets {
    public final Texture playerRightTexture;
    public final Texture enemyTexture;
    public final Texture projectileTexture;
    public final Texture backgroundTexture;
    public final Texture menuBackgroundTexture;
    public final Texture gameOverBackgroundTexture;
    public final Texture whitePixel;
    public final Texture expTexture;
    public final Music backgroundMusic;

    public GameAssets(){
        playerRightTexture = new Texture(Gdx.files.internal("sprites/player/player_right.png"));
        enemyTexture = new Texture(Gdx.files.internal("sprites/enemies/skeleton_2.png"));
        projectileTexture = new Texture(Gdx.files.internal("sprites/projectiles/projectile_purple.png"));
        backgroundTexture = new Texture(Gdx.files.internal("tiles/arena_background_2.png"));
        menuBackgroundTexture = new Texture(Gdx.files.internal("tiles/menu_background.png"));
        gameOverBackgroundTexture = new Texture(Gdx.files.internal("tiles/game_over_background.png"));
        expTexture = new Texture(Gdx.files.internal("sprites/experience/xp_orb.png"));
        whitePixel = createWhitePixel();
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("audio/background_music.ogg"));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.35f);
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
        playerRightTexture.dispose();
        enemyTexture.dispose();
        projectileTexture.dispose();
        backgroundTexture.dispose();
        menuBackgroundTexture.dispose();
        gameOverBackgroundTexture.dispose();
        expTexture.dispose();
        whitePixel.dispose();
        backgroundMusic.dispose();
    }
}
