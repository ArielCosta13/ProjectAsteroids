package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;

public final class WeaponTransformComponent
    implements Component, Pool.Poolable {

    public final Vector2 position = new Vector2();
    public float angleRad;

    @Override
    public void reset() {
        position.setZero();
        angleRad = 0f;
    }
}
