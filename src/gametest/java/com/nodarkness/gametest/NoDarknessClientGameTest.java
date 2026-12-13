package com.nodarkness.gametest;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.monster.warden.Warden;

/** Tries every way the game hands out Darkness; the player must never get it, while other effects still work. */
public class NoDarknessClientGameTest implements FabricClientGameTest {
    @Override
    public void runTest(ClientGameTestContext ctx) {
        try (var world = ctx.worldBuilder().create()) {
            var server = world.getServer();
            server.runCommand("gamemode survival @a");
            server.runCommand("execute as @a at @s run summon minecraft:warden ~4 ~ ~ {NoAI:1b}");
            ctx.waitTicks(5);
            int targeted = server.computeOnServer(s -> {
                var p = s.getPlayerList().getPlayers().getFirst();
                var warden = p.level().getEntitiesOfClass(Warden.class, p.getBoundingBox().inflate(10)).getFirst();
                Warden.applyDarknessAround(p.level(), warden.position(), warden, 20); // the warden's own pulse
                return net.minecraft.world.effect.MobEffectUtil.addEffectToPlayersAround(p.level(), warden, warden.position(), 20,
                        new MobEffectInstance(MobEffects.DARKNESS, 260, 0, false, false), 200).size();
            });
            server.runCommand("effect give @a minecraft:darkness 30");
            server.runCommand("effect give @a minecraft:speed 30");
            ctx.waitTicks(10);
            // client side, as if a server without the mod sent the effect
            ctx.runOnClient(mc -> mc.player.forceAddEffect(new MobEffectInstance(MobEffects.DARKNESS, 200), null));

            String result = server.computeOnServer(s -> {
                var p = s.getPlayerList().getPlayers().getFirst();
                return "serverDarkness=" + p.hasEffect(MobEffects.DARKNESS) + " serverSpeed=" + p.hasEffect(MobEffects.SPEED);
            }) + ctx.computeOnClient(mc -> " clientDarkness=" + mc.player.hasEffect(MobEffects.DARKNESS) + " clientSpeed=" + mc.player.hasEffect(MobEffects.SPEED));
            System.out.println("NODARK targeted=" + targeted + " " + result);
            ctx.takeScreenshot("nodark-warden");
            if (targeted != 1) throw new AssertionError("warden pulse did not reach the player, test is not meaningful: " + targeted);
            if (!result.equals("serverDarkness=false serverSpeed=true clientDarkness=false clientSpeed=true"))
                throw new AssertionError("darkness got through: " + result);
        }
    }
}
