package io.github.projectasteroids.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;

public final class WeaponSocketComponent
    implements Component, Pool.Poolable {

    /**
     * Optional blueprint identifier, such as:
     * "left_cannon", "right_cannon", "missile_01".
     *
     * Avoid changing this every frame.
     */
    public String id;

    /**
     * Position relative to the emplacement's rotation centre,
     * expressed in emplacement-local space.
     */
    public final Vector2 localOffset = new Vector2();

    /**
     * Additional local orientation relative to the emplacement.
     *
     * For example:
     *   0 radians       = points along emplacement local +X
     *   PI / 2 radians  = points along local +Y
     */
    public float localAngleRad;

    /** Whether a weapon is allowed to attach to this socket. */
    public boolean enabled = true;

    @Override
    public void reset() {
        id = null;
        localOffset.setZero();
        localAngleRad = 0f;
        enabled = true;
    }
}
