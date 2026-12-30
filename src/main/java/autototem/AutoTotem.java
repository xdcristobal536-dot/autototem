package autototem;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotem implements ClientModInitializer {
    private int espera = 0;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (espera > 0) { espera--; return; }
            var player = client.player;
            if (player == null || client.interactionManager == null || player.isSpectator()) return;
            // No actuar con un cofre u otro contenedor abierto
            if (player.currentScreenHandler != player.playerScreenHandler) return;
            if (!player.getOffHandStack().isEmpty()) return;
            for (int i = 0; i < 9; i++) {
                if (player.getInventory().getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                    // 36-44 = hotbar; botón 40 = intercambiar con la mano secundaria
                    client.interactionManager.clickSlot(player.playerScreenHandler.syncId,
                            36 + i, 40, SlotActionType.SWAP, player);
                    espera = 3;
                    return;
                }
            }
        });
    }
}
