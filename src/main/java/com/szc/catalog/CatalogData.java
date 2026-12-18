package com.szc.catalog;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

/** Progresso do catálogo compartilhado por todos os jogadores do mundo/servidor. */
public class CatalogData extends SavedData {
    private static final String NAME = "szcatalog_global";
    private final CompoundTag stages = new CompoundTag();

    public static CatalogData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(CatalogData::load, CatalogData::new, NAME);
    }

    public static CatalogData load(CompoundTag tag) {
        CatalogData d = new CatalogData();
        CompoundTag s = tag.getCompound("stages");
        for (String k : s.getAllKeys()) {
            d.stages.putInt(k, s.getInt(k));
        }
        return d;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.put("stages", stages.copy());
        return tag;
    }

    public int getStage(String id) {
        return stages.getInt(id);
    }

    /** Sobe o estágio (nunca desce). Retorna true se mudou. */
    public boolean raise(String id, int stage) {
        if (stages.getInt(id) >= stage) {
            return false;
        }
        stages.putInt(id, stage);
        setDirty();
        return true;
    }
}
