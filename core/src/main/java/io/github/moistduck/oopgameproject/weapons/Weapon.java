package io.github.moistduck.oopgameproject.weapons;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

import io.github.moistduck.oopgameproject.entities.Enemy;
import io.github.moistduck.oopgameproject.entities.Player;

public interface Weapon {
    void update(
        float delta,
        Player player,
        Array<Enemy> enemies
    );

    void render(SpriteBatch batch);

    void upgrade();

    void dispose();
}
