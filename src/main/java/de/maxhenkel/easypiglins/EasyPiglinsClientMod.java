package de.maxhenkel.easypiglins;

import com.mojang.serialization.MapCodec;
import de.maxhenkel.easypiglins.blocks.tileentity.ModTileEntities;
import de.maxhenkel.easypiglins.blocks.tileentity.render.BartererRenderer;
import de.maxhenkel.easypiglins.events.ModSoundEvents;
import de.maxhenkel.easypiglins.gui.BartererScreen;
import de.maxhenkel.easypiglins.gui.Containers;
import de.maxhenkel.easypiglins.items.render.BartererSpecialRenderer;
import de.maxhenkel.easypiglins.items.render.PiglinSpecialRenderer;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = EasyPiglinsMod.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = EasyPiglinsMod.MODID, value = Dist.CLIENT)
public class EasyPiglinsClientMod {

    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS = DependentDeferredRegister.createBlockEntityRenderers(EasyPiglinsMod.MODID);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(EasyPiglinsMod.MODID);
    private static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERERS = DeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, EasyPiglinsMod.MODID);

    public EasyPiglinsClientMod(IEventBus eventBus) {
        BLOCK_ENTITY_RENDERERS.register(eventBus);
        MENU_SCREENS.register(eventBus);
        SPECIAL_MODEL_RENDERERS.register(eventBus);

        SPECIAL_MODEL_RENDERERS.register("barterer", () -> BartererSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("piglin", () -> PiglinSpecialRenderer.Unbaked.MAP_CODEC);

        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.BARTERER, c -> new BartererRenderer());

        MENU_SCREENS.registerScreen(Containers.BREEDER_CONTAINER, BartererScreen::new);
    }

    @SubscribeEvent
    static void clientSetup(FMLClientSetupEvent event) {
        NeoForge.EVENT_BUS.register(new ModSoundEvents());
    }

}
