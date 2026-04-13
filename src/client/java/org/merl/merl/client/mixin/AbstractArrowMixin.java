package org.merl.merl.client.mixin;

import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * VERY IMPORTANT: Removes the 'throw new IllegalArgumentException' from occuring. If this is removed,
 * the entire mod will fall apart.
 */
@Mixin(AbstractArrow.class)
public class AbstractArrowMixin {
    @Redirect(method = "<init>(Lnet/minecraft/world/entity/EntityType;DDDLnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"))
    private static boolean init(ItemStack instance) {
        return false;
        // This code is injected into the start of Minecraft.run()V
    }
}