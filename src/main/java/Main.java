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
            // Handle some shifted characters
            if (c == '#') {
                shiftedType(robot,KeyEvent.VK_3);
                continue;
            }
            if (c == '$') {
                shiftedType(robot,KeyEvent.VK_4);
                continue;
            }
            if (c == '(') {
                shiftedType(robot,KeyEvent.VK_9);
                continue;
            }
            if (c == ')') {
                shiftedType(robot,KeyEvent.VK_0);
                continue;
            }

            // Return/newline... Extra delay
            if (c == 0x0a || c == 0x0d) {
                robot.delay(50);
            }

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
                continue;
            } catch (IllegalArgumentException e) {
                System.out.println("Key code exception for character num "+ (int) c +" '" + c + "'");
            }
        }
    }

    private static void shiftedType(Robot robot, int key) {
        robot.keyPress(KeyEvent.VK_SHIFT);
        robot.delay(20);
        robot.keyPress(key);
        robot.delay(20);
        robot.keyRelease(key);
        robot.keyRelease(KeyEvent.VK_SHIFT);
        robot.delay(20);
    }
}
