package org.merl.merl;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.Function;

import static org.merl.merl.Init.MOD_ID;


public class Merl extends Skeleton implements RangedAttackMob {

    public static Item MERL_GUN = register("merl_gun", BowItem::new, new Item.Properties()
            .enchantable(5)
            .customDamage((itemStack, i, livingEntity, equipmentSlot, runnable) -> 25));
    public static Item MERL_SPAWN_EGG = register("merl_spawn_egg", SpawnEggItem::new, new Item.Properties()
            .spawnEgg(Init.MERL));
    final Identifier I_DONT_KNOW_LOCATION = Identifier.fromNamespaceAndPath(MOD_ID, "i_dont_know");
    final Identifier I_CANT_ASSIST_WITH_THAT_TOPIC = Identifier.fromNamespaceAndPath(MOD_ID, "cant_assist_with_topic");
    final Identifier ONLY_ASSIST_IN_ENGLISH = Identifier.fromNamespaceAndPath(MOD_ID, "english");
    final Identifier EXPERIENCING_HIGH_TRAFFIC = Identifier.fromNamespaceAndPath(MOD_ID, "high_traffic");
    final Identifier ONLY_QUESTIONS_RELATING_TO_MINECRAFT = Identifier.fromNamespaceAndPath(MOD_ID, "question_related_to_minecraft");
    final Identifier ONLY_QUESTIONS_RELATING_TO_MINECRAFT_2 = Identifier.fromNamespaceAndPath(MOD_ID, "question_related_to_minecraft2");
    final Identifier VIOLATES_CONTENT_POLICY = Identifier.fromNamespaceAndPath(MOD_ID, "violated_content_policy");

    protected Merl(EntityType<? extends @NotNull Skeleton> type, Level level) {
        super(type, level);
        this.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BOW));
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.BOW));
    }

    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<@NotNull Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name));

        T item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    static void in() {

    }

    public static AttributeSupplier.@NotNull Builder createMonsterAttributes() {
        Monster.createMonsterAttributes();
        return Monster.createMonsterAttributes().add(Attributes.FOLLOW_RANGE, 35.0F).add(Attributes.MOVEMENT_SPEED, 0.15F).add(Attributes.ATTACK_DAMAGE, 5.0F).add(Attributes.MAX_HEALTH, 1.0f);
    }

    @Override
    public void populateDefaultEquipmentSlots(@NotNull RandomSource random, @NotNull DifficultyInstance difficulty) {
        super.populateDefaultEquipmentSlots(random, difficulty);
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(MERL_GUN));
    }

    @Override
    public void registerGoals() {
        super.registerGoals();

        this.goalSelector.addGoal(1, new RangedAttackGoal(this, 1.2, 50, 50));
        this.goalSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0));
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance instance, @NotNull EntitySpawnReason entitySpawnReason, SpawnGroupData data) {
        this.populateDefaultEquipmentSlots(random, instance);
        return super.finalizeSpawn(level, instance, entitySpawnReason, data);
    }

    @Override
    public @NotNull ItemStack getWeaponItem() {
        return new ItemStack(MERL_GUN);
    }

    @Override
    public @NotNull ItemStack getProjectile(@NotNull ItemStack itemStack) {
        return new ItemStack(MERL_GUN);
    }

    @Override
    public void performRangedAttack(@NotNull LivingEntity entity, float power) {
        power = 5f;
        super.performRangedAttack(entity, power);
    }

    @Override
    public @NotNull SoundEvent getAmbientSound() {
        return calcSound();
    }

    @Override
    public @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.PLAYER_HURT;
    }

    @Override
    public @NotNull SoundEvent getDeathSound() {
        return calcSound();
    }

    public SoundEvent calcSound() {
        int r = (int) (Math.random() * 7);
        Optional<Float> pitch = Optional.of(1f);
        switch (r) {
            case 0 -> {
                return new SoundEvent(I_DONT_KNOW_LOCATION, pitch);
            }
            case 1 -> {
                return new SoundEvent(I_CANT_ASSIST_WITH_THAT_TOPIC, pitch);
            }
            case 2 -> {
                return new SoundEvent(ONLY_ASSIST_IN_ENGLISH, pitch);
            }
            case 3 -> {
                return new SoundEvent(EXPERIENCING_HIGH_TRAFFIC, pitch);
            }
            case 4 -> {
                return new SoundEvent(ONLY_QUESTIONS_RELATING_TO_MINECRAFT, pitch);
            }
            case 5 -> {
                return new SoundEvent(ONLY_QUESTIONS_RELATING_TO_MINECRAFT_2, pitch);
            }
            case 6 -> {
                return new SoundEvent(VIOLATES_CONTENT_POLICY, pitch);
            }
            default -> {
                return new SoundEvent(I_DONT_KNOW_LOCATION, pitch);
            }
        }
    }

    @Override
    public @NotNull SoundEvent getStepSound() {
        return SoundEvents.CHICKEN_STEP.value();
    }
}
