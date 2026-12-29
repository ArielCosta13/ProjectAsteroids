package io.github.projectasteroids.systems;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.MathUtils;
import io.github.projectasteroids.components.Components;
import io.github.projectasteroids.components.RotationComponent;
import io.github.projectasteroids.screens.SystemPriority;


public final class RotationInterpolationSystem
    extends IteratingSystem {

    public RotationInterpolationSystem() {
        super(
            Family.all(RotationComponent.class).get(),
            SystemPriority.ROTATION_INTERPOLATION
        );
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        RotationComponent rotation =
            Components.ROTATION.get(entity);

        float error = shortestAngleDifference(
            rotation.angleRad,
            rotation.targetAngleRad
        );

        if (Math.abs(error) <= rotation.snapThresholdRad) {
            rotation.angleRad = rotation.targetAngleRad;
            return;
        }

        if (rotation.response <= 0f) {
            rotation.angleRad = rotation.targetAngleRad;
            return;
        }

        float alpha =
            1f - (float) Math.exp(-rotation.response * deltaTime);

        rotation.angleRad = normaliseRadians(
            rotation.angleRad + error * alpha
        );
    }

    private static float shortestAngleDifference(
        float fromRad,
        float toRad) {

        float difference = toRad - fromRad;

        return MathUtils.atan2(
            MathUtils.sin(difference),
            MathUtils.cos(difference)
        );
    }

    private static float normaliseRadians(float angleRad) {
        return MathUtils.atan2(
            MathUtils.sin(angleRad),
            MathUtils.cos(angleRad)
        );
    }
}
