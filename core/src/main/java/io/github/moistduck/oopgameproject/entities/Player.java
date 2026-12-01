package io.github.moistduck.oopgameproject.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Player extends GameEntity {
    
    private float health;
    private final float maxHealth;

    private int experience;
    private int level;

    Player(float x, float y){
        super(x,y);
        maxHealth = 100f;
        this.health = maxHealth;

        this.experience = 0;
        this.level = 1;
    }

    public void update(float delta){

    }

    public void render(SpriteBatch batch){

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
