package io.github.moistduck.oopgameproject.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;

import io.github.moistduck.oopgameproject.entities.Player;

public class HUD {
    
    private static final float HUD_WIDTH = 800f;
    private static final float HUD_HEIGHT = 600f;

    // general layout
    private static final float MARGIN = 20f;
    private static final float TEXT_SPACING = 8f;

    // health bar
    private static final float HEALTH_BAR_WIDTH = 200f;
    private static final float HEALTH_BAR_HEIGHT = 14f;

    // xp bar
    private static final float XP_BAR_WIDTH = 200f;
    private static final float XP_BAR_HEIGHT = 10f;

    private static float BAR_GAP = 10f;

    // font settings
    private static final float FONT_SCALE = 1f;

    // Colors
    private static final Color TEXT_COLOR = Color.WHITE;
    private static final Color BAR_BACKGROUND_COLOR = Color.DARK_GRAY;
    private static final Color HEALTH_COLOR = Color.RED;
    private static final Color XP_COLOR = Color.BLUE;

    private final BitmapFont font;
    private final GlyphLayout layout;
    private final Texture whitePixel;
    private final FitViewport viewport;

    public HUD(Texture whitePixel){
        this.whitePixel = whitePixel;

        font = new BitmapFont();
        font.setColor(TEXT_COLOR);
        font.getData().setScale(FONT_SCALE);

        layout = new GlyphLayout();

        viewport = new FitViewport(HUD_WIDTH, HUD_HEIGHT);
    }

    public void render(
        SpriteBatch batch,
        Player player,
        float survivalTIme
    ){
        viewport.apply();

        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();

        // position elements from the top-left corner
        float left = MARGIN;
        float top = HUD_HEIGHT - MARGIN;

        // Health text
        String healthText = String.format(
            "HP: %.0f / %.0f",
            player.getHealth(),
            player.getMaxHealth()
        );

        font.draw(batch, healthText, left, top);

        // health bar
        float healthPercentage = player.getHealth() / player.getMaxHealth();

        healthPercentage= Math.max(0f, Math.min(1f, healthPercentage));

        float healthBarY = top - TEXT_SPACING - HEALTH_BAR_HEIGHT - 20f;

        // health bar background
        batch.setColor(BAR_BACKGROUND_COLOR);

        batch.draw(
            whitePixel, 
            left, 
            healthBarY,
            HEALTH_BAR_WIDTH,
            HEALTH_BAR_HEIGHT
        );

        // current health
        batch.setColor(HEALTH_COLOR);

        batch.draw(
            whitePixel, 
            left, 
            healthBarY,
            HEALTH_BAR_WIDTH * healthPercentage,
            HEALTH_BAR_HEIGHT
        );

        batch.setColor(Color.WHITE);

        // xp progress
        float xpPercentage = player.getExperience() / (float) player.getXpToNextLevel();

        xpPercentage = Math.max(0f, Math.min(1f, xpPercentage));

        float xpBarY = healthBarY - BAR_GAP - XP_BAR_HEIGHT;

        // xp bar background
        batch.setColor(BAR_BACKGROUND_COLOR);

        batch.draw(
            whitePixel, 
            left,
            xpBarY,
            XP_BAR_WIDTH,
            XP_BAR_HEIGHT
        );

        // current xp
        batch.setColor(XP_COLOR);

        batch.draw(
            whitePixel, 
            left, 
            xpBarY,
            XP_BAR_WIDTH * xpPercentage,
            XP_BAR_HEIGHT
        );

        batch.setColor(Color.WHITE);

        // level and xp text
        String progressText = String.format(
            "Level: %d      XP: %d",
            player.getLevel(),
            player.getExperience()
        );

        font.draw(
            batch, 
            progressText, 
            left, 
            healthBarY - TEXT_SPACING - font.getLineHeight()
        );

        // survival timer
        int totalSeconds = (int) survivalTIme;
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;

        String timeText = String.format(
            "Time: %02d:%02d", 
            minutes,
            seconds
        );

        layout.setText(font, timeText);

        // allign timer to the top-right corner
        font.draw(
            batch, 
            layout, 
            HUD_WIDTH - MARGIN - layout.width,
            top
        );

        batch.end();
    }

    public void resize(int width, int height){
        viewport.update(width, height, true);
    }

    public void dispose(){
        font.dispose();
    }
}
