package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

//Hold the value of the emplacement rotation
//plus the ship rotation (this is the real rotation)
public final class WorldRotationComponent
    implements Component, Pool.Poolable {

    public float angleRad;

    @Override
    public void reset() {
        angleRad = 0f;
    }
}
