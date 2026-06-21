package com.example;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.villager.Villager;

public class ExampleMod implements ModInitializer {
    public static final String MOD_ID = "villagerchat";

    @Override
    public void onInitialize() {
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (!world.isClientSide() && entity instanceof Villager && player.isShiftKeyDown()) {
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });
    }
}