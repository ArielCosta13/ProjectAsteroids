package io.github.projectasteroids.components;


import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;

public class TransformComponent implements Component,  Pool.Poolable {
    public final Vector2 position = new Vector2();
    public float rotation = 0f;      // degrees
    /** World-space centre of the emplacement. */
    public final Vector2 scale = new Vector2(1f, 1f);
    public float z = 0f;             // for sorting if needed

    @Override
    public void reset() {
        position.setZero();
    }

}
