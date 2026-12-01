package io.github.moistduck.oopgameproject.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Enemy extends GameEntity{
    private float health;
    private final float maxHealth;

    private final float contactDamage;

    public Enemy(float x, float y){
        super(x,y);
        this.maxHealth = 30f;
        this.health = maxHealth;

        this.contactDamage = 10f;
    }

    public void update(float delta){

    }

    public void render(SpriteBatch batch){

    }
    // combat
    public void takeDamage(float damage){
        if(damage <= 0) return;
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

}
