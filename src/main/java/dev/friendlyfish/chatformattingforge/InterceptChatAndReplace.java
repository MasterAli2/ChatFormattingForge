package dev.friendlyfish.chatformattingforge;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.entity.player.AnvilRepairEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Chatformattingforge.MODID)
public class InterceptChatAndReplace {

    @SubscribeEvent
    public static void onServerChat(ServerChatEvent event) {
        Component originalMessageComponent = event.getMessage();

        String originalMessageString = originalMessageComponent.getString();
        String modifiedlMessageString = replaceAmpersand(originalMessageString);

        event.setMessage(Component.literal(modifiedlMessageString));
    }

    @SubscribeEvent
    public static void onAnvilRepair(AnvilRepairEvent event){
        ItemStack output = event.getOutput();
        String originalName = output.getHoverName().getString();
        output.setHoverName(Component.literal(replaceAmpersand(originalName)));
    }

    private static final char[] ALLOWED_CHARS = {'0','1','2','3','4','5','6','7','8','0','9',
            'a','b','c','d','e','f',
            'k','l','m','n','o','r'}; // example

    public static String replaceAmpersand(String input) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char current = input.charAt(i);

            if (current == '&' && i + 1 < input.length()) {
                char next = input.charAt(i + 1);

                // Check if next character is in ALLOWED_CHARS§
                boolean allowed = false;
                for (char c : ALLOWED_CHARS) {
                    if (c == next) {
                        allowed = true;
                        break;
                    }
                }

                if (allowed) {
                    result.append('§'); // replace &
                } else {
                    result.append(current); // keep &
                }
            } else {
                result.append(current); // keep normal character
            }
        }

        return result.toString();
    }
}
