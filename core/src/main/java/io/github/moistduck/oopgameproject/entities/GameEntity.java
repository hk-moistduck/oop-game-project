package io.github.moistduck.oopgameproject.entities;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public abstract class GameEntity {
    protected final Vector2 position;

    public GameEntity(float x, float y){
        this.position = new Vector2(x,y);
    }

    public abstract void update(float delta);
    public abstract void render(SpriteBatch batch);

    public float getX(){
        return position.x;
    }
    public float getY(){
        return position.y;
    }

    public Vector2 getPosition(){
        return position;
    }
    protected void setPosition(float x, float y){
        position.set(x,y);
    }
    protected void moveBy(float dx, float dy){
        position.add(dx,dy);
    }
}