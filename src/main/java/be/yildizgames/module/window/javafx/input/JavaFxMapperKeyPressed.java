package be.yildizgames.module.window.javafx.input;

import be.yildizgames.common.input.KeyboardListener;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;

public class JavaFxMapperKeyPressed implements EventHandler<KeyEvent> {

    private final KeyboardListener listener;

    public JavaFxMapperKeyPressed(KeyboardListener listener) {
        super();
        this.listener = listener;
    }

    @Override
    public final void handle(final KeyEvent keyEvent) {
        this.listener.keyPressed(JavaFxKeyMapper.getFromCode(keyEvent.getCode()));
    }
}
