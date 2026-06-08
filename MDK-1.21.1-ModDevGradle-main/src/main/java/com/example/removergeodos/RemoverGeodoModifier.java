package com.example.removergeodos;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;

public record RemoverGeodoModifier(HolderSet<Biome> biomes) implements BiomeModifier {

    // Em 1.21.1, usamos mapCodec em vez de create
    public static final MapCodec<RemoverGeodoModifier> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(RemoverGeodoModifier::biomes)
    ).apply(builder, RemoverGeodoModifier::new));

    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {

        // Mudamos para Phase.REMOVE, que é a fase correta para deletar estruturas no NeoForge
        if (phase == Phase.REMOVE && biomes.contains(biome)) {

            for (GenerationStep.Decoration step : GenerationStep.Decoration.values()) {
                builder.getGenerationSettings().getFeatures(step).removeIf(holder ->
                        holder.unwrapKey().map(key -> {
                            String name = key.location().getPath();
                            // Caça e destrói qualquer feature que tenha geode ou amethyst no nome
                            return name.contains("geode") || name.contains("amethyst");
                        }).orElse(false)
                );
            }
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC; // Retorna o MapCodec que criamos
    }
}