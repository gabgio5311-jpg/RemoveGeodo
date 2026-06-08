package com.example.removergeodos;

import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import java.util.function.Supplier;

@Mod("removergeodos")
public class RemoverGeodos {

    // Registro dos Serializadores: Usamos MapCodec no 1.21.1
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, "removergeodos");

    // Registro do seu Modificador
    public static final Supplier<MapCodec<RemoverGeodoModifier>> REMOVER_GEODO_CODEC =
            BIOME_MODIFIER_SERIALIZERS.register("remover_geodo_logic", () -> RemoverGeodoModifier.CODEC);

    // SOLUÇÃO DO GET: No NeoForge 1.21.1, o IEventBus é injetado direto no construtor
    public RemoverGeodos(IEventBus modEventBus) {
        BIOME_MODIFIER_SERIALIZERS.register(modEventBus);
    }
}