package com.example.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.Level;

public class HealingCrystalItem extends Item {
    private static final int HEAL_AMOUNT = 4;

    public HealingCrystalItem(Item.Properties settings) {
        super(settings);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
        Level world = player.level();
        if (!world.isClientSide()) {
            float health = entity.getHealth();
            float maxHealth = entity.getMaxHealth();
            if (health < maxHealth) {
                entity.heal(HEAL_AMOUNT);
                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!world.isClientSide()) {
            float health = player.getHealth();
            float maxHealth = player.getMaxHealth();
            if (health < maxHealth) {
                player.heal(HEAL_AMOUNT);
                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}