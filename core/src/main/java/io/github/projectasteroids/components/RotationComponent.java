package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public final class RotationComponent
    implements Component, Pool.Poolable {

    /** Current interpolated world orientation, in radians. */
    public float angleRad;

    /** Orientation requested by player or AI input. */
    public float targetAngleRad;

    /** Exponential interpolation response rate. */
    public float response = 12f;

    public float snapThresholdRad = 0.0001f;

    @Override
    public void reset() {
        angleRad = 0f;
        targetAngleRad = 0f;
        response = 12f;
        snapThresholdRad = 0.0001f;
    }
}
