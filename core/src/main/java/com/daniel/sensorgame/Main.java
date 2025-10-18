package com.daniel.sensorgame;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture ball;
    private float x, y;
    private float vx, vy;

    @Override
    public void create() {
        batch = new SpriteBatch();
        ball = new Texture("ball.png"); // luego ponemos esta imagen
        x = Gdx.graphics.getWidth() / 2f;
        y = Gdx.graphics.getHeight() / 2f;
    }

    @Override
    public void render() {
        float accelX = Gdx.input.getAccelerometerY(); // corregimos eje
        float accelY = Gdx.input.getAccelerometerX();

        vx += accelX * 0.4f;
        vy += accelY * 0.4f;

        x += vx;
        y += vy;

        // límites
        if (x < 0) { x = 0; vx = -vx * 0.4f; }
        if (x > Gdx.graphics.getWidth() - 100) { x = Gdx.graphics.getWidth() - 100; vx = -vx * 0.4f; }
        if (y < 0) { y = 0; vy = -vy * 0.4f; }
        if (y > Gdx.graphics.getHeight() - 100) { y = Gdx.graphics.getHeight() - 100; vy = -vy * 0.4f; }

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();
        batch.draw(ball, x, y, 100, 100); // fuerza el tamaño a 100x100
        batch.end();
    }


    @Override
    public void dispose() {
        batch.dispose();
        ball.dispose();
    }
}
