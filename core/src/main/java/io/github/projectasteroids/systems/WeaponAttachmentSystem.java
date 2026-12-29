package io.github.projectasteroids.systems;

import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.MathUtils;
import io.github.projectasteroids.components.*;
import io.github.projectasteroids.screens.SystemPriority;


public final class WeaponAttachmentSystem
    extends IteratingSystem {

    private static final ComponentMapper<SocketAttachmentComponent> ATTACHMENT =
        ComponentMapper.getFor(SocketAttachmentComponent.class);

    private static final ComponentMapper<SocketWorldTransformComponent> SOCKET_WORLD =
        ComponentMapper.getFor(SocketWorldTransformComponent.class);

    private static final ComponentMapper<TransformComponent> TRANSFORM =
        ComponentMapper.getFor(TransformComponent.class);

    public WeaponAttachmentSystem() {

        super(
            Family.all(
                SocketAttachmentComponent.class,
                TransformComponent.class
            ).get(),
            500
        );
    }

    @Override
    protected void processEntity(Entity weapon, float deltaTime) {

        SocketAttachmentComponent attachment =
            ATTACHMENT.get(weapon);

        if (attachment.socketEntity == null) {
            return;
        }

        SocketWorldTransformComponent socketWorld =
            SOCKET_WORLD.get(attachment.socketEntity);

        if (socketWorld == null) {
            return;
        }

        TransformComponent weaponTransform =
            TRANSFORM.get(weapon);

        // Weapon follows socket.
        weaponTransform.position.set(socketWorld.position);

        // Weapon inherits socket rotation.
        weaponTransform.rotation =
            socketWorld.angleRad * MathUtils.radiansToDegrees;
    }
}
