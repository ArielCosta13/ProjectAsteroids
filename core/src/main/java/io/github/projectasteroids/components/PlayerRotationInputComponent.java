package io.github.projectasteroids.components;


import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.utils.Pool;

public final class PlayerRotationInputComponent
    implements Component, Pool.Poolable {

    public int rotateCounterClockwiseKey = Input.Keys.A;
    public int rotateClockwiseKey = Input.Keys.D;

    public float angularSpeedRad = 2.5f;

    public boolean limited;
    public float minimumAngleRad;
    public float maximumAngleRad;

    @Override
    public void reset() {
        rotateCounterClockwiseKey = Input.Keys.A;
        rotateClockwiseKey = Input.Keys.D;

        angularSpeedRad = 2.5f;

        limited = false;
        minimumAngleRad = 0f;
        maximumAngleRad = 0f;
    }
}
