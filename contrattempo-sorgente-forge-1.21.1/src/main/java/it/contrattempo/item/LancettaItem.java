package it.contrattempo.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;

/** Tasto destro: quasi ferma i mostri vicini. */
public class LancettaItem extends SwordItem {
    public LancettaItem(Properties properties) { super(Tiers.NETHERITE, properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            for (Monster m : level.getEntitiesOfClass(Monster.class, player.getBoundingBox().inflate(12))) {
                m.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 6), player);
            }
            player.getCooldowns().addCooldown(this, 400);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
