package io.github.moistduck.oopgameproject.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Enemy extends GameEntity{
    private static final float DEFAULT_SPEED = 80f;
    private static final float DEFAULT_HEALTH = 30f;
    private static final float DEFAULT_CONTACT_DAMAGE = 10f;

    private static final float WIDTH = 60f, HEIGHT = 60f;

    //Movement
    private float speed = DEFAULT_SPEED;
    private Player target;

    private final Vector2 direction = new Vector2();
    // health
    private float health;
    private final float maxHealth;
    
    //fight
    private final float contactDamage;

    private final Texture enemyTexture;

    private boolean facingRight;

    public Enemy(float x, float y, Texture texture){
        super(x,y);
        this.maxHealth = DEFAULT_HEALTH;
        this.health = maxHealth;

        this.contactDamage = DEFAULT_CONTACT_DAMAGE;
        this.enemyTexture = texture;
        // this.target = target;
    }

    // the target player enemy will chase
    public void setTarget(Player target){
        this.target = target;
    }

    public Player getTarget(){
        return target;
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
        if (direction.x < 0) {
            facingRight = false;
        } 
        else if (direction.x > 0) {
            facingRight = true;
        }

        if(direction.len()>0){
            direction.nor();
            
            // move towards player
            position.add(direction.x*speed*delta, direction.y*speed*delta);
        }
    }
    @Override 
    public void render(SpriteBatch batch){
        if(enemyTexture == null){
            return;
        }
        batch.draw(enemyTexture, position.x - WIDTH/2f, position.y - HEIGHT/2f, WIDTH/2f,HEIGHT/2f,WIDTH,HEIGHT,
            1f, 1f, 0f, 0, 0, enemyTexture.getWidth(), enemyTexture.getHeight(), !facingRight, false
        );
    }
    // combat methods
    public void takeDamage(float damage){
        if(damage <= 0 || isDead()) return;
        health = Math.max(0, health - damage);
    }
    // used by GameWorld to resolve enemy-enemy collisions
    public void separateBy(float dx, float dy){
        moveBy(dx, dy);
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
