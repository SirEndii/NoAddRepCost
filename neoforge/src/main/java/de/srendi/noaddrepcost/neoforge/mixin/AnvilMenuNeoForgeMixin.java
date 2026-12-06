package de.srendi.noaddrepcost.neoforge.mixin;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AnvilMenu.class)
public class AnvilMenuNeoForgeMixin {

    @Redirect(
            method = "createResultInternal",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;getOrDefault(Lnet/minecraft/core/component/DataComponentType;Ljava/lang/Object;)Ljava/lang/Object;"
            )
    )
    private <T> T noaddrepcost$zeroRepairCost(ItemStack stack, DataComponentType<? extends T> type, T defaultValue) {
        if (type == DataComponents.REPAIR_COST) {
            return defaultValue;
        }
        return stack.getOrDefault(type, defaultValue);
    }
}
