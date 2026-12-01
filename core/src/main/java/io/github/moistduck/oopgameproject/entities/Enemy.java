package io.github.moistduck.oopgameproject.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Enemy extends GameEntity{
    //Movement
    private float speed = 80f;
    private Player target;

    private final Vector2 direction = new Vector2();
    // health
    private float health;
    private final float maxHealth;
    
    //fight
    private final float contactDamage;

    public Enemy(float x, float y){
        super(x,y);
        this.maxHealth = 30f;
        this.health = maxHealth;

        this.contactDamage = 10f;
    }

    // the target player enemy will chase
    public void setTarget(Player target){
        this.target = target;
    }

    @Override
    public void update(float delta){
        // No movement without target
        if(target == null || isDead() || target.isDead()){
            return;
        }
        //direction calculation towards player
        direction.set(target.getPosition()).sub(position);
        // direction.x = direction.x - position.x;
        //this is what the .sub(position) is doing
        // direction.y = direction.y - position.y;

        if(direction.len()>0){
            direction.nor();
            
            // move towards player
            position.add(direction.x*speed*delta, direction.y*speed*delta);
        }
    }
    @Override 
    public void render(SpriteBatch batch){

    }
    // combat methods
    public void takeDamage(float damage){
        if(damage <= 0 || isDead()) return;
        health = Math.max(0, health - damage);
    }
    public float getHealth(){
        return health;
    }
    public float getMaxHealth(){
        return maxHealth;
    }
    public boolean isDead(){
        return health <= 0;
    }
    public float getContactDamage(){
        return contactDamage;
    }

    //Movement methods

    public float getSpeed(){
        return speed;
    }

    public void setSpeed(float speed) {
        if(speed > 0) this.speed = speed;
    }

}
