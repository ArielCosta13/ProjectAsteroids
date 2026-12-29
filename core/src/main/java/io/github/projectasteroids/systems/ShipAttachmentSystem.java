package io.github.projectasteroids.systems;

import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.MathUtils;
import io.github.projectasteroids.components.*;

//Rotates and handle the attachments of a ship
public final class ShipAttachmentSystem
    extends IteratingSystem {

    private static final ComponentMapper<ParentComponent> PARENT =
        ComponentMapper.getFor(ParentComponent.class);

    private static final ComponentMapper<LocalTransformComponent> LOCAL =
        ComponentMapper.getFor(LocalTransformComponent.class);

    private static final ComponentMapper<TransformComponent> TRANSFORM =
        ComponentMapper.getFor(TransformComponent.class);

    private static final ComponentMapper<RotationComponent> ROTATION =
        ComponentMapper.getFor(RotationComponent.class);

    private static final ComponentMapper<WorldRotationComponent> WORLD_ROTATION =
        ComponentMapper.getFor(WorldRotationComponent.class);

    public ShipAttachmentSystem() {
        super(
            Family.all(
                ParentComponent.class,
                LocalTransformComponent.class,
                TransformComponent.class,
                RotationComponent.class,
                WorldRotationComponent.class
            ).get(),
            250
        );
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {

        ParentComponent parent = PARENT.get(entity);
        LocalTransformComponent local = LOCAL.get(entity);

        TransformComponent transform = TRANSFORM.get(entity);
        RotationComponent turretRotation = ROTATION.get(entity);
        WorldRotationComponent worldRotation = WORLD_ROTATION.get(entity);

        if (parent.entity == null) {
            return;
        }

        TransformComponent shipTransform =
            TRANSFORM.get(parent.entity);

        RotationComponent shipRotation =
            ROTATION.get(parent.entity);

        if (shipTransform == null || shipRotation == null) {
            return;
        }

        float shipAngle = shipRotation.angleRad;

        float cos = MathUtils.cos(shipAngle);
        float sin = MathUtils.sin(shipAngle);

        float localX = local.offset.x;
        float localY = local.offset.y;

        // Rotate emplacement offset around ship's centre.
        float rotatedX =
            localX * cos - localY * sin;

        float rotatedY =
            localX * sin + localY * cos;

        // Emplacement follows ship position.
        transform.position.set(
            shipTransform.position.x + rotatedX,
            shipTransform.position.y + rotatedY
        );

        // Turret can rotate independently relative to the ship.
        // Existing world rotation calculation.
        worldRotation.angleRad =
            shipAngle
                + local.angleRad
                + turretRotation.angleRad;

        // NEW: Synchronise the render rotation.
        transform.rotation =
            worldRotation.angleRad * MathUtils.radiansToDegrees;
    }
}
