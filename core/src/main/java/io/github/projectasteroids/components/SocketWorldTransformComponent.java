package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;

public final class SocketWorldTransformComponent
    implements Component, Pool.Poolable {

    /** Rotated offset before parent translation is applied. */
    public final Vector2 rotatedOffset = new Vector2();

    /** Final world position of the socket. */
    public final Vector2 position = new Vector2();

    /** Final world orientation of the socket. */
    public float angleRad;

    @Override
    public void reset() {
        rotatedOffset.setZero();
        position.setZero();
        angleRad = 0f;
    }
}
