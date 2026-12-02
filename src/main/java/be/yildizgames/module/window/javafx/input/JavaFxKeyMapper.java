/*
 * This file is part of the Yildiz-Engine project, licenced under the MIT License  (MIT)
 *
 *  Copyright (c) 2019 Grégory Van den Borre
 *
 *  More infos available: https://engine.yildiz-games.be
 *
 *  Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated
 *  documentation files (the "Software"), to deal in the Software without restriction, including without
 *  limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 *  of the Software, and to permit persons to whom the Software is furnished to do so,
 *  subject to the following conditions:
 *
 *  The above copyright notice and this permission notice shall be included in all copies or substantial
 *  portions of the Software.
 *
 *  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE
 *  WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS
 *  OR COPYRIGHT  HOLDERS BE LIABLE FOR ANY CLAIM,
 *  DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 *  OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE  SOFTWARE.
 *
 */

package be.yildizgames.module.window.javafx.input;

import be.yildizgames.common.input.KeyboardInput;
import javafx.scene.input.KeyCode;

import java.util.EnumMap;

/**
 * @author Grégory Van den Borre
 */
public class JavaFxKeyMapper {

    private static final EnumMap<KeyCode, KeyboardInput> mapping = new EnumMap<>(KeyCode.class);
    private static final EnumMap<KeyboardInput, KeyCode> reverse = new EnumMap<>(KeyboardInput.class);

    static {
        put(KeyCode.AT, KeyboardInput.AT);
        put(KeyCode.PERIOD, KeyboardInput.PERIOD);
        put(KeyCode.AMPERSAND, KeyboardInput.AMPERSAND);
        put(KeyCode.EQUALS, KeyboardInput.EQUALS);
        put(KeyCode.PLUS, KeyboardInput.PLUS);
        put(KeyCode.MINUS, KeyboardInput.MINUS);
        put(KeyCode.STAR, KeyboardInput.STAR);
        put(KeyCode.EXCLAMATION_MARK, KeyboardInput.EXCLAMATION);
        put(KeyCode.SLASH, KeyboardInput.SLASH);
        put(KeyCode.DOLLAR, KeyboardInput.DOLLAR);
        put(KeyCode.ENTER, KeyboardInput.ENTER);
        put(KeyCode.ESCAPE, KeyboardInput.ESC);
        put(KeyCode.BACK_SPACE, KeyboardInput.BACK_SPACE);
        put(KeyCode.DELETE, KeyboardInput.DELETE);
        put(KeyCode.UP, KeyboardInput.UP);
        put(KeyCode.DOWN, KeyboardInput.DOWN);
        put(KeyCode.LEFT, KeyboardInput.LEFT);
        put(KeyCode.RIGHT, KeyboardInput.RIGHT);
        put(KeyCode.ALT, KeyboardInput.ALT);
        put(KeyCode.CONTROL, KeyboardInput.CTRL);
        put(KeyCode.SHIFT, KeyboardInput.SHIFT);
        put(KeyCode.PAGE_UP, KeyboardInput.PAGE_UP);
        put(KeyCode.PAGE_DOWN, KeyboardInput.PAGE_DOWN);
        put(KeyCode.F1, KeyboardInput.F1);
        put(KeyCode.F2, KeyboardInput.F2);
        put(KeyCode.F3, KeyboardInput.F3);
        put(KeyCode.F4, KeyboardInput.F4);
        put(KeyCode.F5, KeyboardInput.F5);
        put(KeyCode.F6, KeyboardInput.F6);
        put(KeyCode.F7, KeyboardInput.F7);
        put(KeyCode.F8, KeyboardInput.F8);
        put(KeyCode.F9, KeyboardInput.F9);
        put(KeyCode.F10, KeyboardInput.F10);
        put(KeyCode.F11, KeyboardInput.F11);
        put(KeyCode.F12, KeyboardInput.F12);
        put(KeyCode.A, KeyboardInput.A);
        put(KeyCode.B, KeyboardInput.B);
        put(KeyCode.C, KeyboardInput.C);
        put(KeyCode.D, KeyboardInput.D);
        put(KeyCode.E, KeyboardInput.E);
        put(KeyCode.F, KeyboardInput.F);
        put(KeyCode.G, KeyboardInput.G);
        put(KeyCode.H, KeyboardInput.H);
        put(KeyCode.I, KeyboardInput.I);
        put(KeyCode.J, KeyboardInput.J);
        put(KeyCode.K, KeyboardInput.K);
        put(KeyCode.L, KeyboardInput.L);
        put(KeyCode.M, KeyboardInput.M);
        put(KeyCode.N, KeyboardInput.N);
        put(KeyCode.O, KeyboardInput.O);
        put(KeyCode.P, KeyboardInput.P);
        put(KeyCode.Q, KeyboardInput.Q);
        put(KeyCode.R, KeyboardInput.R);
        put(KeyCode.S, KeyboardInput.S);
        put(KeyCode.T, KeyboardInput.T);
        put(KeyCode.U, KeyboardInput.U);
        put(KeyCode.V, KeyboardInput.V);
        put(KeyCode.W, KeyboardInput.W);
        put(KeyCode.X, KeyboardInput.X);
        put(KeyCode.Y, KeyboardInput.Y);
        put(KeyCode.Z, KeyboardInput.Z);
    }

    private static void put(KeyCode code, KeyboardInput key) {
        mapping.put(code, key);
        reverse.put(key, code);
    }

    private JavaFxKeyMapper() {

    }

    public static KeyboardInput getFromCode(KeyCode code) {
        return mapping.get(code);
    }

    public static KeyCode getFromKey(KeyboardInput key) {
        return reverse.get(key);
    }
}
