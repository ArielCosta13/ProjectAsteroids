package io.github.projectasteroids.systems;


import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.MathUtils;
import io.github.projectasteroids.components.*;
import io.github.projectasteroids.screens.SystemPriority;


public final class WeaponSocketTransformSystem
    extends IteratingSystem {

    private static final ComponentMapper<ParentComponent> PARENT =
        ComponentMapper.getFor(ParentComponent.class);

    private static final ComponentMapper<WeaponSocketComponent> SOCKET =
        ComponentMapper.getFor(WeaponSocketComponent.class);

    private static final ComponentMapper<SocketWorldTransformComponent> SOCKET_WORLD =
        ComponentMapper.getFor(SocketWorldTransformComponent.class);

    private static final ComponentMapper<TransformComponent> TRANSFORM =
        ComponentMapper.getFor(TransformComponent.class);

    private static final ComponentMapper<WorldRotationComponent> WORLD_ROTATION =
        ComponentMapper.getFor(WorldRotationComponent.class);

    private static final ComponentMapper<RotationMatrixComponent> MATRIX =
        ComponentMapper.getFor(RotationMatrixComponent.class);

    public WeaponSocketTransformSystem() {

        super(
            Family.all(
                ParentComponent.class,
                WeaponSocketComponent.class,
                SocketWorldTransformComponent.class,
                TransformComponent.class
            ).get(),
            400
        );
    }

    @Override
    protected void processEntity(
        Entity socketEntity,
        float deltaTime) {

        ParentComponent parent =
            PARENT.get(socketEntity);

        WeaponSocketComponent socket =
            SOCKET.get(socketEntity);

        SocketWorldTransformComponent socketWorld =
            SOCKET_WORLD.get(socketEntity);

        TransformComponent transform =
            TRANSFORM.get(socketEntity);

        if (parent.entity == null || !socket.enabled) {
            return;
        }

        TransformComponent emplacementTransform =
            TRANSFORM.get(parent.entity);

        WorldRotationComponent emplacementRotation =
            WORLD_ROTATION.get(parent.entity);

        RotationMatrixComponent emplacementMatrix =
            MATRIX.get(parent.entity);

        if (emplacementTransform == null
            || emplacementRotation == null
            || emplacementMatrix == null) {
            return;
        }

        // Rotate local socket offset using the emplacement matrix.
        socketWorld.rotatedOffset
            .set(socket.localOffset)
            .mul(emplacementMatrix.localToWorldRotation);

        // Calculate socket's world-space position.
        socketWorld.position
            .set(emplacementTransform.position)
            .add(socketWorld.rotatedOffset);

        // Socket inherits emplacement orientation.
        socketWorld.angleRad =
            emplacementRotation.angleRad
                + socket.localAngleRad;

        // Synchronise position with the universal transform.
        transform.position.set(socketWorld.position);

        // Convert radians to degrees for rendering.
        transform.rotation =
            socketWorld.angleRad * MathUtils.radiansToDegrees;
    }
}
