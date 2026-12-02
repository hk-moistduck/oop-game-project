package io.github.moistduck.oopgameproject.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Player extends GameEntity {
    
    private static final float DEFAULT_HEALTH = 100f;
    private static final float DEFAULT_SPEED = 200f;

    private static final float WIDTH = 48f;
    private static final float HEIGHT = 48f;

    private float health;
    private final float maxHealth; 

    private float speed = DEFAULT_SPEED;
    private final Vector2 velocity = new Vector2();

    private int experience;
    private int level;

    private Texture playerTexture;

    public Player(float x, float y, Texture texture){
        super(x,y);
        this.maxHealth = DEFAULT_HEALTH;
        this.health = maxHealth;

        this.experience = 0;
        this.level = 1;
        
        this.playerTexture = texture;
    }

    public void update(float delta){
        velocity.set(0f,0f); // set 0 at first

        //keyboard input
        if(Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)){
            velocity.y += 1;
        }
        if(Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)){
            velocity.y -= 1;
        }
        if(Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)){
            velocity.x -= 1;
        }
        if(Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)){
            velocity.x += 1;
        }
        //Normalize to make diagonal speed same as other speed
        
        if(velocity.len() > 0){
            velocity.nor();
        }
        
        // Apply movement
        position.add(velocity.x*speed*delta,velocity.y*speed*delta );
    }


    @Override
    public void render(SpriteBatch batch){
        if(playerTexture == null){
            return;
        }
        batch.draw(playerTexture, position.x - WIDTH/2, position.y - HEIGHT/2,WIDTH,HEIGHT);

    }

    // Movement methods

    
    public void move(float dx, float dy){
        float delta = Gdx.graphics.getDeltaTime();

        velocity.set(dx,dy);

        if(velocity.len()>0){
            velocity.nor();
        }
        position.add(velocity.x*speed*delta, velocity.y*speed*delta);

    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        if(speed > 0) this.speed = speed;
    }



    // Health

    public void takeDamage(float damage){
        if(damage <=0 ) return;

        health = Math.max(0, health - damage);
    }

    public void heal(float amount){
        if(amount <= 0) return;

        health = Math.min(maxHealth, health + amount);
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

    // XP point
    public void addExperience(int amount){
        if(amount <= 0) return;
        experience += amount;
    }

    public int getExperience(){
        return experience;
    }
    
    public int getLevel() {
        return level;
    }

}
