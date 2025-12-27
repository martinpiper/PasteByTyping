import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws AWTException, IOException, UnsupportedFlavorException {
        Robot robot = new Robot();

        // Establish window focus where the mouse pointer is...
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);

        for (int i = 3 ; i >= 1 ; i--) {
            System.out.println("Pasting in... " + i);
//            robot.delay(1000);
        }

        System.out.println("PasteByTyping getting clipboard...");
        String data = (String) Toolkit.getDefaultToolkit()
                .getSystemClipboard().getData(DataFlavor.stringFlavor);
        System.out.println("Clipboard: " + data);

        for (char c : data.toCharArray()) {
            try {
//                System.out.println("Processing char "+ (int) c +" '" + c + "'");
                boolean shiftPressed = false;
                if (Character.isUpperCase(c)) {
                    c = Character.toLowerCase(c);
                    shiftPressed = true;
                    robot.keyPress(KeyEvent.VK_SHIFT);
                    robot.delay(10);
                }

                int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
                if (KeyEvent.CHAR_UNDEFINED == keyCode) {
                    System.out.println("Key code not found for character '" + (int) c + "'");
                    continue;
                }
                robot.keyPress(keyCode);
                robot.delay(20);
                robot.keyRelease(keyCode);
                robot.delay(10);
                if (shiftPressed) {
                    robot.keyRelease(KeyEvent.VK_SHIFT);
                    robot.delay(10);
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Key code exception for character num "+ (int) c +" '" + c + "'");
            }

            // Return/newline...
            if (c == 0x0a || c == 0x0d) {
                robot.delay(50);
            }
        }
    }
}
