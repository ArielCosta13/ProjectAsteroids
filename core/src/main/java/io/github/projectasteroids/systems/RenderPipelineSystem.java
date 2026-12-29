package io.github.projectasteroids.systems;


import com.badlogic.ashley.core.*;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.projectasteroids.components.RenderLayerComponent;
import io.github.projectasteroids.components.TextureComponent;
import io.github.projectasteroids.components.TransformComponent;
import io.github.projectasteroids.ecsutil.RenderLayer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;

public final class RenderPipelineSystem extends EntitySystem {

    private static final ComponentMapper<TransformComponent> tm =
        ComponentMapper.getFor(TransformComponent.class);

    private static final ComponentMapper<TextureComponent> texm =
        ComponentMapper.getFor(TextureComponent.class);

    private static final ComponentMapper<RenderLayerComponent> lm =
        ComponentMapper.getFor(RenderLayerComponent.class);

    private static final Comparator<Entity> Z_COMPARATOR =
        (a, b) -> Float.compare(
            tm.get(a).z,
            tm.get(b).z
        );

    private final SpriteBatch batch;
    private final OrthographicCamera camera;

    private ImmutableArray<Entity> entities;

    private final EnumMap<RenderLayer, ArrayList<Entity>> layers =
        new EnumMap<>(RenderLayer.class);

    private final RenderLayer[] layerOrder =
        RenderLayer.values();

    public RenderPipelineSystem(
        SpriteBatch batch,
        OrthographicCamera camera) {

        // Execute rendering after all transform systems.
        super(700);

        this.batch = batch;
        this.camera = camera;

        // Allocate each layer list once.
        for (RenderLayer layer : layerOrder) {
            layers.put(layer, new ArrayList<>(64));
        }
    }

    @Override
    public void addedToEngine(Engine engine) {

        entities = engine.getEntitiesFor(
            Family.all(
                TransformComponent.class,
                TextureComponent.class,
                RenderLayerComponent.class
            ).get()
        );
    }

    @Override
    public void removedFromEngine(Engine engine) {
        entities = null;

        for (RenderLayer layer : layerOrder) {
            layers.get(layer).clear();
        }
    }

    @Override
    public void update(float deltaTime) {

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        // Reuse existing collections.
        for (RenderLayer layer : layerOrder) {
            layers.get(layer).clear();
        }

        // Group visible entities by rendering layer.
        for (int i = 0; i < entities.size(); i++) {

            Entity entity = entities.get(i);

            RenderLayerComponent renderLayer = lm.get(entity);

            if (!renderLayer.visible) {
                continue;
            }

            layers.get(renderLayer.layer).add(entity);
        }

        batch.begin();

        for (RenderLayer layer : layerOrder) {

            ArrayList<Entity> list = layers.get(layer);

            // Sort by Z within each layer.
            list.sort(Z_COMPARATOR);

            for (int i = 0; i < list.size(); i++) {
                renderEntity(list.get(i));
            }
        }

        batch.end();
    }

    private void renderEntity(Entity entity) {

        TransformComponent transform = tm.get(entity);
        TextureComponent texture = texm.get(entity);

        if (texture.region == null) {
            return;
        }

        float width = texture.region.getRegionWidth();
        float height = texture.region.getRegionHeight();

        // Sprite pivot, expressed relative to its bottom-left corner.
        float originX = texture.centreX;
        float originY = texture.centreY;

        // Transform position represents the world-space pivot.
        float drawX = transform.position.x - originX;
        float drawY = transform.position.y - originY;

        batch.draw(
            texture.region,

            drawX,
            drawY,

            originX,
            originY,

            width,
            height,

            transform.scale.x,
            transform.scale.y,

            // World rotation in degrees.
            transform.rotation
        );
    }
}
