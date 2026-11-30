
package ir.ironman.client;

import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(
    modid = "ironmanpersian",
    bus = Mod.EventBusSubscriber.Bus.MOD,
    value = Dist.CLIENT
)
public class ClientSetup {

    public static final KeyMapping SKILL_KEY =
        new KeyMapping(
            "key.ironmanpersian.skilltree",
            GLFW.GLFW_KEY_K,
            "category.ironmanpersian"
        );

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(SKILL_KEY);
    }
}
