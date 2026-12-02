package be.yildizgames.module.window.javafx.input;

import be.yildizgames.common.input.KeyboardListener;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;

public class JavaFxMapperKeyReleased implements EventHandler<KeyEvent> {

    private final KeyboardListener listener;

    public JavaFxMapperKeyReleased(KeyboardListener listener) {
        super();
        this.listener = listener;
    }

    @Override
    public final void handle(final KeyEvent keyEvent) {
        this.listener.keyReleased(JavaFxKeyMapper.getFromCode(keyEvent.getCode()));
    }
}
