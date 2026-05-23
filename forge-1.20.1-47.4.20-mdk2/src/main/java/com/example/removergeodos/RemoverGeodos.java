package com.example.removergeodos;

import com.mojang.serialization.Codec;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("removergeodos")
public class RemoverGeodos {
    // Registro dos Serializadores
    public static final DeferredRegister<Codec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, "removergeodos");

    // Registro do seu Modificador específico
    public static final RegistryObject<Codec<RemoverGeodoModifier>> REMOVER_GEODO_CODEC =
            BIOME_MODIFIER_SERIALIZERS.register("remover_geodo_logic", () -> RemoverGeodoModifier.CODEC);

    public RemoverGeodos() {
        // SOLUÇÃO PARA O ERRO DO GET:
        // Em vez de FMLJavaModLoadingContext.get(), usamos a variável direta
        IEventBus bus = net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus();

        BIOME_MODIFIER_SERIALIZERS.register(bus);
    }
}