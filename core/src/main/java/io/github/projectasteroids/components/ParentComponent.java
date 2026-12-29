package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.Entity;
import com.badlogic.gdx.utils.Pool;

public final class ParentComponent
    implements Component, Pool.Poolable {

    public Entity entity;

    @Override
    public void reset() {
        entity = null;
    }
}
