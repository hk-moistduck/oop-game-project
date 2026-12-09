package io.github.moistduck.oopgameproject.weapons;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import io.github.moistduck.oopgameproject.entities.Enemy;
import io.github.moistduck.oopgameproject.entities.Player;
import io.github.moistduck.oopgameproject.entities.Projectile;

public class BasicWeapon implements Weapon {
    
    // default weapon stat
    private static final float DEFAULT_DAMAGE = 10f;
    private static final float DAMAGE_INCREASE_PER_LEVEL = 1.5f;

    private static final float DEFAULT_ATTACK_INTERVAL = 1.2f;
    private static final float DEFAULT_PROJECTILE_SPEED = 200f;
    private static final float DEFAULT_ATTACK_RANGE = 250f;

    private static final float ENEMY_COLLISION_RADIUS = 12f;

    // burst shot settings
    private static final float BURST_SHOT_INTERVAL = 0.10f;
    private static final int DOUBLE_SHOT_LEVEL = 5;

    // current weapon stat
    private float damage = DEFAULT_DAMAGE;
    private float attackInterval = DEFAULT_ATTACK_INTERVAL;
    private float projectileSpeed = DEFAULT_PROJECTILE_SPEED;
    private float attackRange = DEFAULT_ATTACK_RANGE;

    private float enemyCollisionRadius = ENEMY_COLLISION_RADIUS;

    // time remaining until next attack
    private float attackTimer = 0f;

    // active projectiles
    private final Array<Projectile> projectiles;

    // weapon progression
    private int weaponLevel = 1;
    private int projectilePerAttack = 1;

    // burst attack state
    private int burstShotRemaining = 0;
    private float burstTimer = 0f;
    private Enemy burstTarget;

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

        // check whether a second burst projectile is pending
        if(burstShotRemaining > 0){
            burstTimer -= deltaTime;
            
            if(burstTimer <= 0f){
                Enemy target = burstTarget;
                // if original target has died, find another
                if(target == null || target.isDead()){
                    target = findNearestEnemy(player, enemies);
                }
                // fire the second projectile
                if(target != null){
                    fireProjectile(player, target);
                }
                burstShotRemaining--;
                if(burstShotRemaining > 0){
                    burstTimer = BURST_SHOT_INTERVAL;
                }
                else{
                    burstTarget = null;
                }
            }
            // finish processing the burst before another normal attack
            return;
        }

        if(attackTimer <= 0f){
            Enemy target = findNearestEnemy(player, enemies);
            if(target != null){
                // fire the first projectile
                fireProjectile(player, target);
                // start normal attack cooldown
                attackTimer = attackInterval;
                // prepare remaining burst projectiles
                burstShotRemaining = projectilePerAttack - 1;
                if(burstShotRemaining > 0){
                    burstTarget = target;
                    burstTimer = BURST_SHOT_INTERVAL;
                }
            }
        }
    }

    @Override
    public void upgrade() {
        weaponLevel++;
        // increase damage every level
        damage += DAMAGE_INCREASE_PER_LEVEL;

        // unlock double projectiles at level 5
        if(weaponLevel >= DOUBLE_SHOT_LEVEL){
            projectilePerAttack = 2;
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

    public float getDamage() {
        return damage;
    }

    public int getWeaponLevel() {
        return weaponLevel;
    }

    public int getProjectilePerAttack() {
        return projectilePerAttack;
    }
}
