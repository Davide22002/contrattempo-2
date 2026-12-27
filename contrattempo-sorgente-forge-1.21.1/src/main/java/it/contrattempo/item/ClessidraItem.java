package it.contrattempo.item;

import it.contrattempo.Contrattempo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

/** Tienila in mano e salta: dopo 8 blocchi di caduta cambi dimensione. */
public class ClessidraItem extends Item {
    public static final ResourceKey<Level> DIMENSIONE =
            ResourceKey.create(Registries.DIMENSION, Contrattempo.id("contrattempo"));

    public ClessidraItem(Properties properties) { super(properties); }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (!(entity instanceof ServerPlayer player) || player.fallDistance < 8 || player.isSpectator()) return;
        if (!selected && player.getOffhandItem() != stack) return;

        boolean dentro = level.dimension() == DIMENSIONE;
        ServerLevel meta = player.server.getLevel(dentro ? Level.OVERWORLD : DIMENSIONE);
        if (meta == null) return;

        BlockPos arrivo = dentro ? meta.getSharedSpawnPos().above() : new BlockPos(0, 180, 0);
        if (!dentro) {
            for (BlockPos p : BlockPos.betweenClosed(arrivo.offset(-3, -1, -3), arrivo.offset(3, -1, 3))) {
                meta.setBlockAndUpdate(p, Blocks.POLISHED_DEEPSLATE.defaultBlockState());
            }
        }
        player.fallDistance = 0;
        player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 400, 0));
        player.teleportTo(meta, arrivo.getX() + 0.5, arrivo.getY() + 1, arrivo.getZ() + 0.5,
                player.getYRot(), player.getXRot());
    }
}
