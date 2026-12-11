package com.daldon.stayloyal;

import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.common.MinecraftForge;

@Mod("stayloyal")
public final class StayLoyal {
    public StayLoyal() {
        if (FMLEnvironment.dist == Dist.DEDICATED_SERVER) {
            MinecraftForge.EVENT_BUS.register(this);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onCommand(CommandEvent event) {
        String input = event.getParseResults().getReader().getString();
        if (CommandPolicy.isAllowed(input)) {
            return;
        }
        event.setCanceled(true);
        event.getParseResults().getContext().getSource().sendFailure(
                Component.literal("[StayLoyal] Command blocked. Stay loyal to your survival world."));
    }
}
