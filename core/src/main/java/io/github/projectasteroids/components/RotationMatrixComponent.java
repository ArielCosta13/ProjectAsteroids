package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.utils.Pool;

// This derived component caches one rotation matrix per emplacement
public final class RotationMatrixComponent
    implements Component, Pool.Poolable {

    /**
     * Rotates a local-space vector into emplacement-oriented space.
     *
     * Translation is deliberately excluded. The emplacement position is
     * added after rotating the socket offset.
     */
    public final Matrix3 localToWorldRotation = new Matrix3();

    @Override
    public void reset() {
        localToWorldRotation.idt();
    }
}
