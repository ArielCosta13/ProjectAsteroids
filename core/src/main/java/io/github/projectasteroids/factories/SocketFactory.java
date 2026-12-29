package io.github.projectasteroids.factories;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.math.MathUtils;
import io.github.projectasteroids.components.ParentComponent;
import io.github.projectasteroids.components.SocketWorldTransformComponent;
import io.github.projectasteroids.components.WeaponSocketComponent;

public final class SocketFactory {

    private SocketFactory() {}


    public static Entity createSocket(
        PooledEngine engine,
        Entity emplacement,
        String socketId,
        float localX,
        float localY,
        float localAngleDeg) {

        Entity socketEntity = engine.createEntity();

        ParentComponent parent =
            engine.createComponent(ParentComponent.class);

        WeaponSocketComponent socket =
            engine.createComponent(WeaponSocketComponent.class);

        SocketWorldTransformComponent worldTransform =
            engine.createComponent(
                SocketWorldTransformComponent.class
            );

        parent.entity = emplacement;

        socket.id = socketId;
        socket.localOffset.set(localX, localY);
        socket.localAngleRad =
            localAngleDeg * MathUtils.degreesToRadians;

        socketEntity.add(parent);
        socketEntity.add(socket);
        socketEntity.add(worldTransform);

        engine.addEntity(socketEntity);

        return socketEntity;
    }
}
