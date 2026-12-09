package io.github.moistduck.oopgameproject.systems;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import io.github.moistduck.oopgameproject.entities.Enemy;
import io.github.moistduck.oopgameproject.entities.Player;

public class EnemySpawner {
    private static final float DEFAULT_SPAWN_INTERVAL = 2.4f;
    private static final float MIN_SPAWN_INTERVAL = 1.3f;
    private static final float SPAWN_RADIUS = 400f;
    private static final int MAX_ENEMIES = 30;

    private float spawnTimer;
    private float spawnInterval = DEFAULT_SPAWN_INTERVAL;

    private final Array<Enemy> enemies;
    private final Player player;
    private final Texture enemyTexture;
    
    EnemySpawner(Array<Enemy> enemies, Player player, Texture enemyTexture){
        this.enemies = enemies;
        this.player = player;
        this.enemyTexture = enemyTexture;

        this.spawnTimer = 0f;
    }

    public void update(float delta){
        spawnTimer += delta;

        if(spawnTimer >= spawnInterval){
            spawnTimer = 0f;

            if(enemies.size < MAX_ENEMIES){
                spawnEnemy();
            }
        }
    }

    private void spawnEnemy(){
        // random angle around player
        float angle = MathUtils.random(MathUtils.PI2);
        float x = player.getX() + SPAWN_RADIUS * MathUtils.cos(angle);
        float y = player.getY() + SPAWN_RADIUS * MathUtils.sin(angle);
        
        Enemy enemy = new Enemy(x,y,enemyTexture);
        
        //Make enemy chase player
        enemy.setTarget(player);
        enemies.add(enemy);
    }

    public void increaseDifficulty(int playerLevel) {
        float newInterval = DEFAULT_SPAWN_INTERVAL - (playerLevel / 2) * 0.2f;
        spawnInterval = Math.max(MIN_SPAWN_INTERVAL, newInterval);
    }

    public void reset(){
        spawnTimer = 0f;
    }





}
