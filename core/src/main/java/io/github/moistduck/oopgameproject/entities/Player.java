package io.github.moistduck.oopgameproject.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

import io.github.moistduck.oopgameproject.systems.GameWorld;

public class Player extends GameEntity {
    
    private static final float DEFAULT_HEALTH = 100f;
    private static final float DEFAULT_SPEED = 150f;

    private static final float WIDTH = 48f;
    private static final float HEIGHT = 48f;

    private static final int FIRST_LEVEL_XP = 20;
    private static final int XP_INCREASE_PER_LEVEL = 10;

    private float health;
    private final float maxHealth; 

    private float speed = DEFAULT_SPEED;
    private final Vector2 velocity = new Vector2();

    private int experience;
    private int level;
    private int xpToNextLevel;

    private  final Texture playerRightTexture;
    private boolean facingRight = true;

    public Player(float x, float y, Texture playerRightTexture){
        super(x,y);
        this.maxHealth = DEFAULT_HEALTH;
        this.health = maxHealth;

        this.experience = 0;
        this.level = 1;
        xpToNextLevel = FIRST_LEVEL_XP;

        this.playerRightTexture = playerRightTexture;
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

        // remember the last horizontal direction
        if(velocity.x < 0){
            facingRight = false;
        }

        else if(velocity.x > 0){
            facingRight = true;
        }

        //Normalize to make diagonal speed same as other speed
        
        if(velocity.len() > 0){
            velocity.nor();
        }
        
        // Apply movement
        if( borderCheck(velocity,delta)){
        position.add(velocity.x*speed*delta,velocity.y*speed*delta );
        }
    }

    boolean borderCheck(Vector2 velocity, float delta){
        float worldHeight = GameWorld.getWorldHeight();
        float worldWidth = GameWorld.getWorldWidth();
        if( getX() + velocity.x*speed*delta > 20 && getX() + velocity.x*speed*delta < worldWidth-20 && 
            getY() + velocity.y*speed*delta < worldHeight -20 && getY() + velocity.y*speed*delta > 20) return true;
        else return false;
        
    }

    @Override
    public void render(SpriteBatch batch){
        batch.draw(playerRightTexture, position.x - WIDTH/2, position.y - HEIGHT/2,WIDTH/2,HEIGHT/2,WIDTH,HEIGHT,
                    1f, 1f, 0f, 0, 0, playerRightTexture.getWidth(), playerRightTexture.getHeight(), !facingRight, false
        );
    }

    // Movement methods

    
    public void move(float dx, float dy){
        float delta = Gdx.graphics.getDeltaTime();
        velocity.set(dx,dy);
    
        if(velocity.len()>0){
            velocity.nor();
        }
        //adding position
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
    public int addExperience(int amount){
        if(amount <= 0) return 0;
        experience += amount;
        int levelsToGain = 0;

        // level ups
        while(experience >= xpToNextLevel){
            experience -= xpToNextLevel;
            level++;
            xpToNextLevel += XP_INCREASE_PER_LEVEL;
            levelsToGain++;
        }
        return levelsToGain;
    }

    public int getExperience(){
        return experience;
    }
    
    public int getLevel() {
        return level;
    }

    public int getXpToNextLevel() {
        return xpToNextLevel;
    }
}
