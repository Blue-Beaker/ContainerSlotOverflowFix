package io.bluebeaker.containeroverflowfix.mixin;

import net.minecraft.entity.player.EntityPlayerMP;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(EntityPlayerMP.class)
public abstract class MixinEntityPlayerMP {
//    @Redirect(method = "sendSlotContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/NetHandlerPlayServer;sendPacket(Lnet/minecraft/network/Packet;)V"))
//    public void handleSetSlot(NetHandlerPlayServer instance, Packet<?> packet){
//        // Test wrong slot ID
//        if(packet instanceof SPacketSetSlot){
//            SPacketSetSlot packet1 = (SPacketSetSlot) packet;
//            instance.sendPacket(new SPacketSetSlot(packet1.getWindowId(), packet1.getSlot()+1, packet1.getStack()));
//        }
//    }
}
