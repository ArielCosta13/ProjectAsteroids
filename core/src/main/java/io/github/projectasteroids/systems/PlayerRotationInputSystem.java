package io.github.projectasteroids.systems;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.MathUtils;
import io.github.projectasteroids.components.Components;
import io.github.projectasteroids.components.PlayerRotationInputComponent;
import io.github.projectasteroids.components.RotationComponent;
import io.github.projectasteroids.screens.SystemPriority;


public final class PlayerRotationInputSystem extends IteratingSystem {

    public PlayerRotationInputSystem() {
        super(
            Family.all(
                RotationComponent.class,
                PlayerRotationInputComponent.class
            ).get(),
            SystemPriority.INPUT
        );
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        RotationComponent rotation =
            Components.ROTATION.get(entity);

        PlayerRotationInputComponent input =
            Components.INPUT.get(entity);

        float direction = 0f;

        if (Gdx.input.isKeyPressed(input.rotateCounterClockwiseKey)) {
            direction += 1f;
        }

        if (Gdx.input.isKeyPressed(input.rotateClockwiseKey)) {
            direction -= 1f;
        }

        if (direction == 0f) {
            return;
        }

        rotation.targetAngleRad +=
            direction * input.angularSpeedRad * deltaTime;

        if (input.limited) {
            rotation.targetAngleRad = MathUtils.clamp(
                rotation.targetAngleRad,
                input.minimumAngleRad,
                input.maximumAngleRad
            );
        } else {
            rotation.targetAngleRad =
                normaliseRadians(rotation.targetAngleRad);
        }
    }

    private static float normaliseRadians(float angleRad) {
        return MathUtils.atan2(
            MathUtils.sin(angleRad),
            MathUtils.cos(angleRad)
        );
    }
}
