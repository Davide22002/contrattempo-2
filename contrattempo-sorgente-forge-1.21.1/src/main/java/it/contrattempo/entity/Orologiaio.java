package it.contrattempo.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Boss: sotto meta' vita le braccia girano come lancette. Vanno saltate. */
public class Orologiaio extends Monster {
    private static final EntityDataAccessor<Float> ANGOLO =
            SynchedEntityData.defineId(Orologiaio.class, EntityDataSerializers.FLOAT);
    private final ServerBossEvent barra = new ServerBossEvent(getType().getDescription(),
            BossEvent.BossBarColor.YELLOW, BossEvent.BossBarOverlay.NOTCHED_10);

    public Orologiaio(EntityType<? extends Orologiaio> type, Level level) {
        super(type, level);
        this.xpReward = 150;
    }

    public static AttributeSupplier.Builder attributi() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 300)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 40);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ANGOLO, 0F);
    }

    public float angolo() { return entityData.get(ANGOLO); }

    public boolean inFuria() { return getHealth() < getMaxHealth() / 2; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, false));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 16F));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        barra.setProgress(getHealth() / getMaxHealth());
        if (!inFuria() || !(level() instanceof ServerLevel server)) return;

        float angolo = (angolo() + 4F) % 360F;
        entityData.set(ANGOLO, angolo);
        for (int lato = 0; lato < 2; lato++) {
            double rad = Math.toRadians(angolo + lato * 180);
            Vec3 dir = new Vec3(Math.cos(rad), 0, Math.sin(rad));
            for (int d = 2; d <= 10; d++) {
                Vec3 p = position().add(dir.scale(d));
                server.sendParticles(ParticleTypes.WAX_ON, p.x, p.y + 0.3, p.z, 1, 0, 0, 0, 0);
                for (Player player : server.players()) {
                    if (player.position().distanceTo(p) < 0.9) {
                        player.hurt(damageSources().mobAttack(this), 6F);
                    }
                }
            }
        }
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        barra.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        barra.removePlayer(player);
    }

    @Override
    public boolean removeWhenFarAway(double distanza) { return false; }
}
