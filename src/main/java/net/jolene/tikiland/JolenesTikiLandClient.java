package net.jolene.tikiland;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.jolene.tikiland.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import static net.jolene.tikiland.block.ModBlocks.TIKI_IDOL;

public class JolenesTikiLandClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.putBlock(TIKI_IDOL, BlockRenderLayer.CUTOUT);
    }
}