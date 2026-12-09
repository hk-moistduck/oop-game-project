package io.github.moistduck.oopgameproject.weapons;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import io.github.moistduck.oopgameproject.entities.Enemy;
import io.github.moistduck.oopgameproject.entities.Player;
import io.github.moistduck.oopgameproject.entities.Projectile;

public class BasicWeapon implements Weapon {
    
    // weapon stat
    private float damage = 10f;
    private float attackInterval = 1.2f;
    private float projectileSpeed = 200f;
    private float attackRange = 250f;

    private float enemyCollisionRadius = 12f;

    // time remaining until next attack
    private float attackTimer = 0f;

    // active projectiles
    private final Array<Projectile> projectiles;

    // shared projectile textures
    private final Texture projectileTexture;

    public BasicWeapon(Texture projectileTexture){
        this.projectileTexture = projectileTexture;
        this.projectiles = new Array<>();
    }

    @Override 
    public void update(
        float deltaTime,
        Player player,
        Array<Enemy> enemies
    ){
        // 1. update attack cooldown
        attackTimer -= deltaTime;

        // 2. update existing projectiles
        updateProjectiles(deltaTime, enemies);

        // 3. Find nearest living enemy
        Enemy target = findNearestEnemy(player, enemies);

        // 4. Fire if an enemy is in range
        // and the weapon cooldown has finished
        if(target != null && attackTimer <= 0f){
            fireProjectile(player, target);

            attackTimer = attackInterval;
        }
    }

    private Enemy findNearestEnemy(
        Player player,
        Array<Enemy> enemies
    ){
        Enemy nearestEnemy = null;

        float shortestDistanceSqaured = attackRange * attackRange;

        for (Enemy enemy : enemies) {
            // ignore defeated enemies
            if(enemy.isDead()){
                continue;
            }

            // calculate squared distance
            float distanceSqaured = player.getPosition().dst2(enemy.getPosition());

            // only consider enemies within attack range
            if(distanceSqaured <= shortestDistanceSqaured){
                shortestDistanceSqaured = distanceSqaured;

                nearestEnemy = enemy;
            }
        }

        return nearestEnemy;
    }

    private void fireProjectile(Player player, Enemy target){
        // calculate direction from player to enemy
        Vector2 direction = new Vector2(
            target.getPosition().x - player.getPosition().x,
            target.getPosition().y - player.getPosition().y
        );

        // avoid creating a projectile with zero direction
        if(direction.isZero()){
            return;
        }

        direction.nor();

        // create projectile at player's position
        Projectile projectile = new Projectile(
            player.getPosition().x,
            player.getPosition().y,
            direction,
            projectileSpeed, 
            damage, 
            projectileTexture
        );

        projectiles.add(projectile);
    }

    private void updateProjectiles(
        float deltaTime,
        Array<Enemy> enemies
    ){
        // iterate backwards because we may remove projectiles
        for(int i = projectiles.size - 1; i >= 0; i--){
            Projectile projectile = projectiles.get(i);

            // move projectile
            projectile.update(deltaTime);

            // remove expired projectile
            if(!projectile.isActive()){
                projectiles.removeIndex(i);
                continue;
            }

            // check collision with enemies
            for (Enemy enemy : enemies) {
                // ignore defeated enemies
                if(enemy.isDead()){
                    continue;
                }

                float collisionDistance =
                        enemyCollisionRadius + projectile.getSize() / 2f;

                float collisionDistanceSqaured = collisionDistance * collisionDistance;
                
                float distanceSqaured = projectile.getPosition().dst2(enemy.getPosition());

                // projectile hits enemy
                if(distanceSqaured <= collisionDistanceSqaured){
                    enemy.takeDamage(projectile.getDamage());

                    projectile.deactivate();

                    break;
                }
            }

            // remove projectile after collision
            if(!projectile.isActive()){
                projectiles.removeIndex(i);
            }
        }
    }

    @Override 
    public void render(SpriteBatch batch){
        for (Projectile projectile : projectiles) {
            projectile.render(batch);
        }
    }

    @Override 
    public void dispose(){
        // clear projectiles
        projectiles.clear();

    }

    public float getAttackInterval() {
        return attackInterval;
    }

    public float getAttackRange() {
        return attackRange;
    }

    public int getProjectileCount(){
        return projectiles.size;
    }
}
