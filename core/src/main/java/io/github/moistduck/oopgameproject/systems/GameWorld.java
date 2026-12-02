package io.github.moistduck.oopgameproject.systems;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import io.github.moistduck.oopgameproject.entities.Enemy;
import io.github.moistduck.oopgameproject.entities.Player;
import io.github.moistduck.oopgameproject.weapons.BasicWeapon;

public class GameWorld {
    private static final float PLAYER_CONTACT_RADIUS = 18f;
    private static final float ENEMY_CONTACT_RADIUS = 16f;
    private static final float DAMAGE_COOLDOWN = 0.6f;
    
    private final Player player;
    private final EnemySpawner enemySpawner;
    private final Array<Enemy> enemies;
    private final BasicWeapon weapon;
    private float damageTimer;
    private float survivalTime;

    public GameWorld(float worldWidth, float worldHeight, Texture playerTexture, Texture enemyTexture, Texture projectileTexture){
        
        player = new Player(worldWidth/2f, worldHeight/2f, playerTexture);
        enemies = new Array<>();
        enemySpawner = new EnemySpawner(enemies, player, enemyTexture);
        weapon = new BasicWeapon(projectileTexture);
        damageTimer = 0f;
        survivalTime = 0f;
    }

    public void update(float delta){
        if(player.isDead()){
            return;
        }

        survivalTime += delta;
        
        //update player
        player.update(delta);
        
        //spawn enemies
        enemySpawner.update(delta);
        
        //update enemies
        for(Enemy x : enemies){
            x.update(delta);
        }
        //update weapon and projectiles
        weapon.update(delta, player, enemies);
        //player contact damage
        handlePlayerCollisions(delta);
        //remove defeated enemies
        removeDeadEnemies();
    }

    private void handlePlayerCollisions(float delta){
        damageTimer -= delta;

        if(damageTimer > 0f){
            return;
        }
        for(Enemy enemy : enemies){
            if(enemy.isDead()){
                continue;
            }

            float collisionDistance = PLAYER_CONTACT_RADIUS + ENEMY_CONTACT_RADIUS;
            float distanceSquared = (player.getX() - enemy.getX())*(player.getX() - enemy.getX()) + (player.getY() - enemy.getY())*(player.getY() - enemy.getY());
            if(distanceSquared <= collisionDistance*collisionDistance){
                player.takeDamage(enemy.getContactDamage());
                damageTimer = DAMAGE_COOLDOWN;
                break;
            }
        }
    
    }

    private void removeDeadEnemies(){
        for(int i=0; i<enemies.size; i++){
            Enemy e = enemies.get(i);
            if(e.isDead()){
                enemies.removeIndex(i);
            }
        }
    }

    public void render(SpriteBatch batch){
        //render enemies
        for(Enemy enemy: enemies){
            enemy.render(batch);
        }
        //player render
        player.render(batch);
        //weapon render
        weapon.render(batch);
    }

    public Player getPlayer(){
        return player;
    }

    public Array<Enemy> getEnemies(){
        return enemies;
    }

    public float getSurvivalTime(){
        return survivalTime;
    }

    public  boolean isGameOver(){
        return player.isDead();
    }
    
    public BasicWeapon getWeapon(){
        return weapon;
    }

    public void dispose(){
        weapon.dispose();
        enemies.clear();
    }

}
