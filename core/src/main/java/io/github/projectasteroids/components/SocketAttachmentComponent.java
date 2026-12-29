package io.github.projectasteroids.components;


import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.Entity;
import com.badlogic.gdx.utils.Pool;

public final class SocketAttachmentComponent
    implements Component, Pool.Poolable {

    public Entity socketEntity;

    @Override
    public void reset() {
        socketEntity = null;
    }
}
