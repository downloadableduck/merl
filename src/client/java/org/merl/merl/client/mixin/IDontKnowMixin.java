package org.merl.merl.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.locale.Language;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Language.class)
public class IDontKnowMixin {
    @Inject(method = "getOrDefault(Ljava/lang/String;)Ljava/lang/String;", at = @At("HEAD"), cancellable = true)
    public void onGetOrDefault(String key, CallbackInfoReturnable<String> cir) {
        LocalPlayer player = Minecraft.getInstance().player;

        if (player != null && key.contains("entity.merl.merl")) {
            int r = (int) (Math.random() * 6);
            String val;
            switch (r) {
                case 1 ->
                        val = "Your last message contains language that violates our content policy. Please reword your response.";
                case 2 -> val = "I don't know the answer to that. Can I help you with a question related to Minecraft?";
                case 3 ->
                        val = "I don't know how to help with that. Can I assist you with a question related to Minecraft Support?";
                case 4 -> val = "I can't assist with that topic.";
                case 5 ->
                        val = "I can only provide support in English right now. Can I help you with a question related to 'Minecraft Support'?";
                case 6 ->
                        val = "We are currently experiencing higher traffic than expected. Please wait a moment and resend your last message.";
                default -> val = "I don't know.";
            }
            cir.setReturnValue(val);
        }
    }
}
