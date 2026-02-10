package dev.friendlyfish.chatformattingforge.mixin;

import net.minecraft.SharedConstants;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(SharedConstants.class)
abstract class FormatMixin {
    @ModifyConstant(method = "Lnet/minecraft/SharedConstants;isAllowedChatCharacter(C)Z", constant = @Constant(intValue = 167))
    private static int injected(int value){
        return 0;
    }
}

