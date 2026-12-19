package de.bauloo.killfx;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
public final class BaulooKillFx implements ClientModInitializer {
    public static final Config CONFIG = new Config();
    @Override public void onInitializeClient() {
        CONFIG.load();
      var key = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.bauloo_kill_fx.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_M, KeyBinding.Category.create(Identifier.of("bauloo_kill_fx", "main"))));
        ClientTickEvents.END_CLIENT_TICK.register(client -> { while (key.wasPressed()) client.setScreen(new KillFxScreen()); });
    }
}
