package fr.arsuup.nontnt;

import net.minecraft.world.entity.item.PrimedTnt;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.ExplosionEvent;

@Mod(PasdeTNT.MODID)
public class PasdeTNT {
    public static final String MODID = "nontnt";

    public PasdeTNT() {
        NeoForge.EVENT_BUS.register(PasdeTNT.class);
    }

    @SubscribeEvent
    public static void onExplosionDetonate(ExplosionEvent.Detonate event) {
        event.getAffectedBlocks().clear();
    }
}