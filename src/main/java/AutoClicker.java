import org.jnativehook.GlobalScreen;
import org.jnativehook.keyboard.NativeKeyEvent;
import org.jnativehook.keyboard.NativeKeyListener;

import java.awt.*;
import java.awt.event.InputEvent;
import java.util.concurrent.atomic.AtomicBoolean;

public class AutoClicker implements NativeKeyListener {
    private static final AtomicBoolean isRunning = new AtomicBoolean(false);
    private static Robot robot;

    public static void main(String[] args) throws Exception {
        robot = new Robot();

        // Register the global key listener
        GlobalScreen.registerNativeHook(); //enables listening on global keyboard events
        GlobalScreen.addNativeKeyListener(new AutoClicker());

        System.out.println("Press Q to toggle autoclicker on/off. Press ESC to exit.");

        // Keep the program alive
        while (true) {
            if (isRunning.get()) {
                robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
                robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
                Thread.sleep(200); // delay between clicks
            } else {
                Thread.sleep(50); // if not running then small delay before it checks if running again
            }
        }
    }

    @Override
    public void nativeKeyPressed(NativeKeyEvent e) {
        if (e.getKeyCode() == NativeKeyEvent.VC_Q) {
            isRunning.set(!isRunning.get());
            System.out.println("Autoclicker: " + (isRunning.get() ? "ON" : "OFF"));
        }

        if (e.getKeyCode() == NativeKeyEvent.VC_ESCAPE) {
            System.out.println("Exiting...");
            try {
                GlobalScreen.unregisterNativeHook();
            } catch (Exception ignored) {}
            System.exit(0);
        }
    }

    @Override public void nativeKeyReleased(NativeKeyEvent e) {}
    @Override public void nativeKeyTyped(NativeKeyEvent e) {}
}
