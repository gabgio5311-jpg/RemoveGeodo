package com.example.removergeodos;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ModifiableBiomeInfo;

public record RemoverGeodoModifier(HolderSet<Biome> biomes) implements BiomeModifier {

    // Definimos o CODEC aqui dentro para não dar erro de "get" em outra classe
    public static final Codec<RemoverGeodoModifier> CODEC = RecordCodecBuilder.create(builder -> builder.group(
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(RemoverGeodoModifier::biomes)
    ).apply(builder, RemoverGeodoModifier::new));

    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase == Phase.ADD && biomes.contains(biome)) {
            // Isso vai varrer todos os tipos de decoração (lagoas, árvores, minérios, geodos)
            for (GenerationStep.Decoration step : GenerationStep.Decoration.values()) {
                builder.getGenerationSettings().getFeatures(step).removeIf(holder ->
                        holder.unwrapKey().map(key -> {
                            String name = key.location().getPath();
                            return name.contains("geode") || name.contains("amethyst");
                        }).orElse(false)
                );
            }
        }
    }

    @Override
    public Codec<? extends BiomeModifier> codec() {
        return CODEC; // Agora ele usa o codec que está logo ali em cima
    }
 }

