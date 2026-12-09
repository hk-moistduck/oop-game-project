package io.github.moistduck.oopgameproject.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Projectile extends GameEntity {
    private final Vector2 direction;

    private final float speed;
    private final float damage;

    private final float maxLifetime;
    private float lifetime;

    private final float size;
    private final Texture texture;

    private boolean active;

    public Projectile(
        float x,
        float y,
        Vector2 direction,
        float speed,
        float damage,
        Texture texture
    ){
        super(x, y);
        this.direction = new Vector2(direction).nor();
        this.speed = speed;
        this.damage = damage;
        this.texture = texture;
        this.size = 18f;
        this.maxLifetime = 2f;
        this.lifetime = 0f;
        this.active = true;
    }

    @Override 
    public void update(float deltaTime){
        if(!active) return;

        // move projectiles in its firing direction
        moveBy(direction.x * speed * deltaTime, direction.y * speed * deltaTime);

        // track projectile lifetime
        lifetime += deltaTime;

        // remove projectile after its lifetime expires
        if(lifetime >= maxLifetime){
            active = false;
        }
    }

    @Override 
    public void render(SpriteBatch batch){
        if(!active || texture == null) return;

        batch.draw(
            texture,
            getX() - size / 2f,
            getY() - size / 2f,
            size,
            size
        );
    }

    public float getDamage() {
        return damage;
    }

    public float getSize() {
        return size;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate(){
        active = false;
    }
}
