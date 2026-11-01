package io.github.projectasteroids;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import io.github.projectasteroids.assetmanagers.GameAssets;
import io.github.projectasteroids.assetmanagers.graphics.TextureConfig;
import io.github.projectasteroids.components.MovementComponent;
import io.github.projectasteroids.components.RenderLayerComponent;
import io.github.projectasteroids.components.TextureComponent;
import io.github.projectasteroids.components.TransformComponent;
import io.github.projectasteroids.ecsutil.RenderLayer;
import io.github.projectasteroids.screens.GameScreen;
import io.github.projectasteroids.screens.MainMenuScreen;
import io.github.projectasteroids.systems.MovementSystem;
import io.github.projectasteroids.systems.PlayerInputSystem;
import io.github.projectasteroids.systems.RenderPipelineSystem;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {
  // private SpriteBatch batch;
    private Texture image;
    PooledEngine engine;
    public GameAssets assetsManager;

    @Override
    public void create() {

        //Sets the starting screen of the game
        setScreen(new MainMenuScreen(this));
    }

    @Override
    public void render() {
        //IMPORTANT: Without this call screen wont render
        super.render();

    }

    @Override
    public void dispose() {
        //batch.dispose();
        //image.dispose();
        if (screen != null) {screen.dispose();}
    }
}
