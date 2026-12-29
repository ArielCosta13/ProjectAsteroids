package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;


public final class Components {

    public static final ComponentMapper<WorldRotationComponent> WORLD_ROTATION =
        ComponentMapper.getFor(WorldRotationComponent.class);

    private Components() {}

    public static final ComponentMapper<TransformComponent> TRANSFORM =
        ComponentMapper.getFor(TransformComponent.class);

    public static final ComponentMapper<RotationComponent> ROTATION =
        ComponentMapper.getFor(RotationComponent.class);

    public static final ComponentMapper<RotationMatrixComponent> ROTATION_MATRIX =
        ComponentMapper.getFor(RotationMatrixComponent.class);

    public static final ComponentMapper<PlayerRotationInputComponent> INPUT =
        ComponentMapper.getFor(PlayerRotationInputComponent.class);

    public static final ComponentMapper<ParentComponent> PARENT =
        ComponentMapper.getFor(ParentComponent.class);

    public static final ComponentMapper<WeaponSocketComponent> SOCKET =
        ComponentMapper.getFor(WeaponSocketComponent.class);

    public static final ComponentMapper<SocketWorldTransformComponent> SOCKET_WORLD =
        ComponentMapper.getFor(SocketWorldTransformComponent.class);
}
