package io.github.projectasteroids.systems;



import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.MathUtils;
import io.github.projectasteroids.components.RotationMatrixComponent;
import io.github.projectasteroids.components.WorldRotationComponent;


public final class RotationMatrixSystem
    extends IteratingSystem {

    private static final ComponentMapper<WorldRotationComponent> WORLD_ROTATION =
        ComponentMapper.getFor(WorldRotationComponent.class);

    private static final ComponentMapper<RotationMatrixComponent> MATRIX =
        ComponentMapper.getFor(RotationMatrixComponent.class);

    public RotationMatrixSystem() {
        super(
            Family.all(
                WorldRotationComponent.class,
                RotationMatrixComponent.class
            ).get(),
            300
        );
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {

        WorldRotationComponent rotation =
            WORLD_ROTATION.get(entity);

        RotationMatrixComponent matrixComponent =
            MATRIX.get(entity);

        float angle = rotation.angleRad;

        float cos = MathUtils.cos(angle);
        float sin = MathUtils.sin(angle);

        float[] m = matrixComponent.localToWorldRotation.val;

        m[Matrix3.M00] = cos;
        m[Matrix3.M01] = -sin;
        m[Matrix3.M02] = 0f;

        m[Matrix3.M10] = sin;
        m[Matrix3.M11] = cos;
        m[Matrix3.M12] = 0f;

        m[Matrix3.M20] = 0f;
        m[Matrix3.M21] = 0f;
        m[Matrix3.M22] = 1f;
    }
}
