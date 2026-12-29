package io.github.projectasteroids.factories;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import io.github.projectasteroids.components.PlayerRotationInputComponent;
import io.github.projectasteroids.components.RotationComponent;
import io.github.projectasteroids.components.RotationMatrixComponent;
import io.github.projectasteroids.components.TransformComponent;


public final class WeaponEmplacementFactory {

    private WeaponEmplacementFactory() {}

    public static Entity createEmplacement(
        PooledEngine engine,
        float worldX,
        float worldY) {

        Entity entity = engine.createEntity();

        TransformComponent transform =
            engine.createComponent(TransformComponent.class);

        RotationComponent rotation =
            engine.createComponent(RotationComponent.class);

        RotationMatrixComponent matrix =
            engine.createComponent(RotationMatrixComponent.class);

        PlayerRotationInputComponent input =
            engine.createComponent(
                PlayerRotationInputComponent.class
            );

        transform.position.set(worldX, worldY);
        transform.z = 0.5f;
        transform.scale.set(1.0f, 1.0f);

        rotation.angleRad = 0f;
        rotation.targetAngleRad = 0f;
        rotation.response = 12f;

        input.rotateCounterClockwiseKey = Input.Keys.A;
        input.rotateClockwiseKey = Input.Keys.D;
        input.angularSpeedRad =
            120f * MathUtils.degreesToRadians;

        entity.add(transform);
        entity.add(rotation);
        entity.add(matrix);
        entity.add(input);

        engine.addEntity(entity);

        return entity;
    }


}
