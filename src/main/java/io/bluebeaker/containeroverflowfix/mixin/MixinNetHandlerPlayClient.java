package io.bluebeaker.containeroverflowfix.mixin;

import io.bluebeaker.containeroverflowfix.ContainerOverflowFix;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(NetHandlerPlayClient.class)
public abstract class MixinNetHandlerPlayClient {
    @Redirect(method = "handleSetSlot",at = @At(value = "INVOKE", target = "Lnet/minecraft/inventory/Container;putStackInSlot(ILnet/minecraft/item/ItemStack;)V",ordinal = 1))
    public void handleSetSlot(Container instance, int slotID, ItemStack stack){
        if(slotID>=instance.inventorySlots.size()){
            ContainerOverflowFix.getLogger().error("Caught a wrong SetSlot package setting slot {} in window {} with {} slots ! Closing current container",slotID,instance.windowId,instance.inventorySlots.size());
            return;
//            if(Minecraft.getMinecraft().currentScreen instanceof GuiContainer)
//                Minecraft.getMinecraft().displayGuiScreen(null);
//            return;
        }
        instance.putStackInSlot(slotID,stack);
    }
}
