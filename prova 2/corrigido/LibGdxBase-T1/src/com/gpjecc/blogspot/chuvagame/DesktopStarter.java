package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

public class DesktopStarter {

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("SimpleGame-LibGDX");
        config.setWindowedMode(800, 600);
        config.setResizable(false);
        new Lwjgl3Application(new SimpleGame(), config);
    }
}