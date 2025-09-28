package me.zipestudio.totemsounds.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import me.zipestudio.totemsounds.client.TotemSoundManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.sound.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class TotemSoundMixin {

    @Invoker("getActiveTotemOfUndying")
    static ItemStack invokeGetActiveTotemOfUndying(PlayerEntity player) {
        throw new AssertionError();
    }

    @ModifyArg(
            method = "onEntityStatus",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/world/ClientWorld;playSound(DDDLnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FFZ)V"
            ),
            index = 3
    )
    private SoundEvent replaceTotemSound(SoundEvent original, @Local EntityStatusS2CPacket packet) {
        if (packet.getStatus() != 35) return original;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) return original;

        var entity = packet.getEntity(client.world);
        if (!(entity instanceof PlayerEntity player)) return original;

        ItemStack stack = invokeGetActiveTotemOfUndying(player);
        if (!stack.isOf(Items.TOTEM_OF_UNDYING)) {
            return original;
        }

        var nameComp = stack.get(DataComponentTypes.CUSTOM_NAME);
        if (nameComp == null) return original;

        String rawName = nameComp.getString().trim();
        if (rawName.isEmpty()) {
            return original;
        }

        var soundId = TotemSoundManager.register(rawName);
        if (soundId == null) return original;

        return SoundEvent.of(soundId);
    }

}