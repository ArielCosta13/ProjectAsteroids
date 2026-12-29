package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;

public final class LocalTransformComponent
    implements Component, Pool.Poolable {

    public final Vector2 offset = new Vector2();

    public float angleRad;

    @Override
    public void reset() {
        offset.setZero();
        angleRad = 0f;
    }
}
