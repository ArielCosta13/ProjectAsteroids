package io.github.projectasteroids.screens;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import io.github.projectasteroids.Main;
import io.github.projectasteroids.assetmanagers.GameAssets;
import io.github.projectasteroids.assetmanagers.graphics.TextureConfig;
import io.github.projectasteroids.components.*;
import io.github.projectasteroids.ecsutil.RenderLayer;
import io.github.projectasteroids.factories.WeaponEmplacementFactory;
import io.github.projectasteroids.systems.*;

public class GameScreen implements Screen {
    private SpriteBatch batch;
    private Texture image;
    PooledEngine engine;
    public GameAssets assetsManager;
    private final Main game;
    OrthographicCamera camera;
    /**
     *
     */


    public GameScreen(Main game) {this.game = game;}


    @Override
    public void show() {
        engine = new PooledEngine();
        assetsManager = new GameAssets();
        batch = new SpriteBatch();
        camera = new OrthographicCamera(800, 600);
        loadAssets();
        addSystems();
        addEntities();
    }

    /**
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        engine.update(Gdx.graphics.getDeltaTime());
    }

    /**
     * @param width
     * @param height
     */
    @Override
    public void resize(int width, int height) {

    }

    /**
     *
     */
    @Override
    public void pause() {

    }

    /**
     *
     */
    @Override
    public void resume() {

    }

    /**
     *
     */
    @Override
    public void hide() {

    }

    /**
     *
     */
    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
    }

    private void loadAssets(){
        assetsManager.loadTexture("Heavy Weapons Starcruise.png", TextureConfig.hdSmooth());
        assetsManager.loadTexture("asteroidL.png", TextureConfig.hdSmooth());
        assetsManager.loadTexture("turret_01_mk1.png", TextureConfig.hdSmooth());
        image = new Texture("libgdx.png");
        assetsManager.manager.finishLoading();
    }
    private void addSystems(){
        RenderPipelineSystem renderingSystem = new RenderPipelineSystem(batch, camera);
        MovementSystem movementSystem = new MovementSystem();
        PlayerInputSystem playerInputSystem = new PlayerInputSystem();

        // 100: Reads player/AI commands.
        engine.addSystem(new PlayerRotationInputSystem());

// 200: Interpolates local turret rotation.
        engine.addSystem(new RotationInterpolationSystem());

// 250: Calculates turret world position and rotation.
        engine.addSystem(new ShipAttachmentSystem());

// 300: Builds turret's world rotation matrix.
        engine.addSystem(new RotationMatrixSystem());

// 400: Calculates all socket world transforms.
        engine.addSystem(new WeaponSocketTransformSystem());

// 500: Copies socket transforms into attached weapons.
        engine.addSystem(new WeaponAttachmentSystem());

        engine.addSystem(renderingSystem);
        engine.addSystem(movementSystem);
        engine.addSystem(playerInputSystem);
    }

    private void addEntities(){
        Entity player = engine.createEntity();
        TransformComponent pt = new TransformComponent();
        MovementComponent move = new MovementComponent();
        PlayerRotationInputComponent pir = new PlayerRotationInputComponent();
        RotationComponent rotation = new RotationComponent();
        player.add(pir);
        player.add(rotation);
        pt.position.set(100, 80);
        pt.z = 0.5f;
        pt.scale.set(1.0f, 1.0f);
        player.add(pt);
        player.add(new TextureComponent(assetsManager.getTexture("Heavy Weapons Starcruise.png")));
        RenderLayerComponent pl = new RenderLayerComponent();
        pl.layer = RenderLayer.ACTORS;
        player.add(pl);
        player.add(move);
        engine.addEntity(player);


        Entity emplacement1 = WeaponEmplacementFactory.createEmplacement(engine,50.0f,50.0f);
        emplacement1.add(new TextureComponent(assetsManager.getTexture("turret_01_mk1.png")));
        RenderLayerComponent ple = new RenderLayerComponent();
        WorldRotationComponent wr = new WorldRotationComponent();
        ple.layer = RenderLayer.ACTORS;
        emplacement1.add(ple);
        emplacement1.add(wr);
        //Add the component that hold the local position of the emplacenet on the ship
        LocalTransformComponent loctrans = new LocalTransformComponent();
        loctrans.offset.set(20f, 0f);
        emplacement1.add(loctrans);
        ParentComponent pc = new ParentComponent();
        pc.entity = player;
        emplacement1.add(pc);


        Entity asteroid = engine.createEntity();
        TransformComponent pta = new TransformComponent();
        //MovementComponent movea = new MovementComponent();
        pta.position.set(0, 0);
        pta.z = 0.5f;
        pta.scale.set(1.0f, 1.0f);
        asteroid.add(pta);
        asteroid.add(new TextureComponent(assetsManager.getTexture("asteroidL.png")));
        RenderLayerComponent pla = new RenderLayerComponent();
        pla.layer = RenderLayer.ACTORS;
        asteroid.add(pla);
       // asteroid.add(movea);
        engine.addEntity(asteroid);




    }

}
