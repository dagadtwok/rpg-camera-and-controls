package kunga.rpgcameraandcontrols.input;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public final class Keybinds {
    public static final KeyBinding.Category CATEGORY_RPG_CAMERA_AND_CONTROLS = KeyBinding.Category
            .create(Identifier.of("rpg", "rpg-camera-and-controls"));

    public static KeyBinding TURN_LEFT_KEY;
    public static KeyBinding TURN_RIGHT_KEY;
    public static KeyBinding STRAFE_LEFT_KEY;
    public static KeyBinding STRAFE_RIGHT_KEY;
    public static KeyBinding DROP_ITEM;
    public static KeyBinding OPEN_INVENTORY;
    public static KeyBinding TOGGLE_ZOOM_KEY;
    public static KeyBinding FREE_VIEW;

    public static void register() {
        FREE_VIEW = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rpg.free_view", InputUtil.Type.MOUSE,
                GLFW.GLFW_MOUSE_BUTTON_3, CATEGORY_RPG_CAMERA_AND_CONTROLS));

        TURN_LEFT_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rpg.turn_left", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_A, CATEGORY_RPG_CAMERA_AND_CONTROLS));

        TURN_RIGHT_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rpg.turn_right", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_D, CATEGORY_RPG_CAMERA_AND_CONTROLS));

        STRAFE_LEFT_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rpg.strafe_left",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_Q, CATEGORY_RPG_CAMERA_AND_CONTROLS));

        STRAFE_RIGHT_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rpg.strafe_right",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_E, CATEGORY_RPG_CAMERA_AND_CONTROLS));

        DROP_ITEM = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rpg.drop_item", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_GRAVE_ACCENT, CATEGORY_RPG_CAMERA_AND_CONTROLS));

        OPEN_INVENTORY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rpg.open_inventory",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_B, CATEGORY_RPG_CAMERA_AND_CONTROLS));

        TOGGLE_ZOOM_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.rpg.toggle_zoom",
                InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_ALT, CATEGORY_RPG_CAMERA_AND_CONTROLS));
    }

    public static boolean freeViewKeyIsPressed() {
        return FREE_VIEW.isPressed();
    }
    public static boolean turnLeftKeyIsPressed() {
        return TURN_LEFT_KEY.isPressed();
    }

    public static boolean strafeLeftKeyIsPressed() {
        return STRAFE_LEFT_KEY.isPressed();
    }

    public static boolean turnRightKeyIsPressed() {
        return TURN_RIGHT_KEY.isPressed();
    }

    public static boolean strafeRightKeyIsPressed() {
        return STRAFE_RIGHT_KEY.isPressed();
    }
}