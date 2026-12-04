package dev.arctic.client.module.impl;

import dev.arctic.client.gui.CommandPreviewScreen;
import dev.arctic.client.module.Module;
import dev.arctic.client.module.ModuleCategory;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;

import java.util.UUID;

public final class CommandModule extends Module {
    private static final double DISTANCE = 2.0;
    private ArmorStandEntity display;
    private UUID displayUuid;
    private boolean wasWorldPresent;

    public CommandModule() {
        super("command", "Command", ModuleCategory.MISC);
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    @Override
    protected void onEnable() {
        spawnDisplay();
    }

    @Override
    protected void onDisable() {
        removeDisplay();
    }

    private void tick(MinecraftClient client) {
        if (!isEnabled()) return;
        if (client.world == null || client.player == null) {
            display = null;
            displayUuid = null;
            wasWorldPresent = false;
            return;
        }

        if (display == null || display.isRemoved() || display.getWorld() != client.world) {
            spawnDisplay();
        }

        if (display != null) {
            Vec3d look = client.player.getRotationVec(1.0F);
            Vec3d target = client.player.getPos().add(look.multiply(DISTANCE));
            display.refreshPositionAndAngles(target.x, target.y, target.z,
                    client.player.getYaw(), 0.0F);
        }

        if (client.options.useKey.wasPressed()
                && client.crosshairTarget instanceof EntityHitResult hit
                && displayUuid != null
                && hit.getEntity().getUuid().equals(displayUuid)
                && client.currentScreen == null) {
            client.setScreen(new CommandPreviewScreen());
        }
    }

    private void spawnDisplay() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return;

        removeDisplay();
        Vec3d look = client.player.getRotationVec(1.0F);
        Vec3d pos = client.player.getPos().add(look.multiply(DISTANCE));

        ArmorStandEntity stand = new ArmorStandEntity(client.world, pos.x, pos.y, pos.z);
        stand.setNoGravity(true);
        stand.setInvulnerable(true);
        stand.setCustomName(net.minecraft.text.Text.literal("Arctic Command (visual)"));
        stand.setCustomNameVisible(false);
        stand.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.COMMAND_BLOCK));
        client.world.addEntity(stand);

        display = stand;
        displayUuid = stand.getUuid();
    }

    private void removeDisplay() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (display != null && client.world != null && display.getWorld() == client.world) {
            display.discard();
        }
        display = null;
        displayUuid = null;
    }
}
