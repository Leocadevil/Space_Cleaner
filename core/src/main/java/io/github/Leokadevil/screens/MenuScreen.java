package io.github.Leokadevil.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import io.github.Leokadevil.GameResources;
import io.github.Leokadevil.Main;
import io.github.Leokadevil.components.ButtonView;
import io.github.Leokadevil.components.MovingBackgroundView;
import io.github.Leokadevil.components.TextView;
import io.github.Leokadevil.managers.MemoryManager;

public class MenuScreen extends ScreenAdapter {

    Main myGdxGame;

    MovingBackgroundView backgroundView;
    TextView titleView;
    ButtonView startButtonView;
    ButtonView skinButtonView;
    ButtonView settingsButtonView;
    ButtonView exitButtonView;

    public MenuScreen(Main myGdxGame) {
        this.myGdxGame = myGdxGame;

        backgroundView = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);
        titleView = new TextView(myGdxGame.largeWhiteFont, 180, 960, "Space Cleaner");
        startButtonView = new ButtonView(140, 646, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, "start");
        skinButtonView = new ButtonView(140, 551, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, getSkinButtonText());
        settingsButtonView = new ButtonView(140, 456, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, "settings");
        exitButtonView = new ButtonView(140, 361, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, "exit");
    }

    @Override
    public void show() {
        skinButtonView.setText(getSkinButtonText());
    }

    private String getSkinButtonText() {
        if (!MemoryManager.loadIsSkinUnlocked()) {
            return "skin: locked (5000)";
        }
        return MemoryManager.loadSelectedSkin() == 1 ? "skin: new" : "skin: default";
    }

    @Override
    public void render(float delta) {

        handleInput();

        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        ScreenUtils.clear(Color.CLEAR);

        myGdxGame.batch.begin();

        backgroundView.draw(myGdxGame.batch);
        titleView.draw(myGdxGame.batch);
        exitButtonView.draw(myGdxGame.batch);
        settingsButtonView.draw(myGdxGame.batch);
        skinButtonView.draw(myGdxGame.batch);
        startButtonView.draw(myGdxGame.batch);

        myGdxGame.batch.end();
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {
            myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (startButtonView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                myGdxGame.setScreen(myGdxGame.gameScreen);
            }
            if (skinButtonView.isHit(myGdxGame.touch.x, myGdxGame.touch.y) && MemoryManager.loadIsSkinUnlocked()) {
                int nextSkin = MemoryManager.loadSelectedSkin() == 1 ? 0 : 1;
                MemoryManager.saveSelectedSkin(nextSkin);
                skinButtonView.setText(getSkinButtonText());
            }
            if (exitButtonView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                Gdx.app.exit();
            }
            if (settingsButtonView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                myGdxGame.setScreen(myGdxGame.settingsScreen);
            }
        }
    }
}
