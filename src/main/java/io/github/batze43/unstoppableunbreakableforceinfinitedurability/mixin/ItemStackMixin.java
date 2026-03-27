package io.github.batze43.unstoppableunbreakableforceinfinitedurability.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Shadow
    public int itemId;

    @Shadow
    public abstract Item getItem();

    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    void noDamageUnlessArmor(int entity, Entity par2, CallbackInfo ci){
        boolean isArmor = getItem() instanceof ArmorItem;
        if(!isArmor){
            ci.cancel();
        }
    }

}
