package io.github.moistduck.oopgameproject.systems;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

import io.github.moistduck.oopgameproject.entities.Enemy;
import io.github.moistduck.oopgameproject.entities.Experience;
import io.github.moistduck.oopgameproject.entities.Player;
import io.github.moistduck.oopgameproject.weapons.Weapon;

public class GameWorld {
    private static final float PLAYER_CONTACT_RADIUS = 18f;
    private static final float ENEMY_CONTACT_RADIUS = 16f;
    private static final float DAMAGE_COOLDOWN = 0.6f;
    private static final int XP_PER_EXPERIENCE = 10;
    
    private final Player player;
    private final EnemySpawner enemySpawner;
    private final Array<Enemy> enemies;
    private final Weapon weapon;
    private final Array<Experience> experiences;
    private final Texture expTexture;
    private float damageTimer;
    private float survivalTime;

    private static float worldWidth;
    private static float worldHeight;

    public GameWorld(
        float worldWidth, 
        float worldHeight, 
        Texture playerRightTexture,
        Texture enemyTexture, 
        Texture projectileTexture, 
        Texture expTexture,
        Weapon weapon
    ){
        GameWorld.worldHeight = worldHeight;
        GameWorld.worldWidth = worldWidth;

        player = new Player(worldWidth/2f, worldHeight/2f, playerRightTexture);
        enemies = new Array<>();
        enemySpawner = new EnemySpawner(enemies, player, enemyTexture);
        this.weapon = weapon;
        experiences = new Array<>();
        this.expTexture = expTexture;
        for(Enemy enemy : enemies) experiences.add(new Experience(enemyTexture,enemy));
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
        //update experiences
        for(Experience x : experiences){
            x.update(delta);
        }

        //update weapon and projectiles
        weapon.update(delta, player, enemies);
        //player contact damage
        handlePlayerCollisions(delta);
        //remove defeated enemies
        removeDeadEnemies();
        //remove absorbed exp
        removeAbsorbedExp();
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
        for(int i = enemies.size - 1; i >= 0; i--){
            if(enemies.get(i).isDead()){
                Enemy temp = enemies.get(i); 
                enemies.removeIndex(i);
				experiences.add(new Experience(expTexture, temp));
            }
        }
    }

    private void removeAbsorbedExp(){
        for(int i = experiences.size - 1; i >= 0; i--){
            if(experiences.get(i).isExpDead){
                experiences.removeIndex(i);
                // give xp to player
                int leveIsGained = player.addExperience(XP_PER_EXPERIENCE);
                // upgrade weapon for every level gained
                for(int j = 0; j < leveIsGained; j++){
                    weapon.upgrade();
                }
			}
        }
    }

    public void render(SpriteBatch batch){
        //render experience
        for(Experience xp: experiences){
            xp.render(batch);
        }
        
        //player render
        player.render(batch);
        
        //render enemies
        for(Enemy enemy: enemies){
            enemy.render(batch);
        }
        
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

    public static float getWorldWidth(){
        return worldWidth;
    }
    public static float getWorldHeight(){
        return worldHeight;
    }
    
    public Weapon getWeapon(){
        return weapon;
    }

    public void dispose(){
        weapon.dispose();
        enemies.clear();
        experiences.clear();
    }

}
