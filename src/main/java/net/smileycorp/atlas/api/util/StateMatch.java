package net.smileycorp.atlas.api.util;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.util.function.BiConsumer;
import java.util.function.Predicate;

public interface StateMatch extends Predicate<IBlockState> {

    StateMatch EMPTY = Func::False;

    default boolean isEmpty() {
        return this == EMPTY;
    }

    static StateMatch block(Block block) {
        return state -> state.getBlock() == block;
    }

    static StateMatch state(IBlockState state) {
        return state::equals;
    }

    static StateMatch parse(String str, BiConsumer<String, Exception> errorLogger) {
        int meta = -1;
        try {
            String[] split = str.split(":");
            Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(split[0], split[1]));
            if (block == null) throw new NullPointerException();
            if (split.length > 2) try {
                meta = Integer.parseInt(split[2]);
            } catch (Exception e) {}
            return meta < 0 || meta > 15 ? StateMatch.block(block) : StateMatch.state(block.getStateFromMeta(meta));
        } catch (Exception e) {
            errorLogger.accept("Failed reading blockstate " + str, e);
        }
        return EMPTY;
    }

}
