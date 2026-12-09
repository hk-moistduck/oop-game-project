package io.github.moistduck.oopgameproject.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Experience extends GameEntity{
    
    private final static float SPEED = 250f;
    private final static float SIZE = 20f;

    private final Texture expTexture;
    private final Enemy targetEnemy;
    private final Vector2 direction = new Vector2();
    private final Player targetPlayer; 
    private static final float XP_CONTACT_RADIUS = 100f;
    public boolean isExpDead;
    private boolean isXpActivate;

	public Experience(Texture texture, Enemy enemy){
		super(enemy.getX(), enemy.getY());
        this.expTexture = texture;
        this.targetEnemy = enemy;
        this.targetPlayer = enemy.getTarget();
    }

	@Override
	public void update(float delta) {
        
        if(targetEnemy.isDead()){
            direction.set(targetPlayer.getPosition()).sub(position);
        
        XpActivator();
        if(direction.len() > 0 && isXpActivate){
            direction.nor();
            position.add(direction.x*delta*SPEED, direction.y*delta*SPEED);
            }
        }
        checkCollision();
	}

    private void XpActivator(){
        float playerXpRadius = (targetPlayer.getX()-getX())*(targetPlayer.getX()-getX()) + (targetPlayer.getY()-getY())*(targetPlayer.getY()-getY());
        if(playerXpRadius < XP_CONTACT_RADIUS*XP_CONTACT_RADIUS){
            isXpActivate = true;
        }
    }

	@Override
	public void render(SpriteBatch batch) {
        if(targetEnemy.isDead() && !isExpDead){
            batch.draw(expTexture, getX(), getY(), SIZE, SIZE);
        }
	}

    void checkCollision(){
        float collisionDistance = 20f;
            float distanceSquared = (targetPlayer.getX() - getX())*(targetPlayer.getX() - getX()) + (targetPlayer.getY() - getY())*(targetPlayer.getY() - getY());
            if(distanceSquared <= collisionDistance*collisionDistance){
                isExpDead = true;
            }
    }

}
