package az.zovrax.warmth;

import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.CandleBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class WarmthTracker {
    private static final Map<UUID, Float> WARMTH = new HashMap<>();
    private WarmthTracker() {}

    public static void tick(MinecraftClient client) {
        if (client.world == null) { WARMTH.clear(); return; }
        WARMTH.clear();
        for (AbstractClientPlayerEntity player : client.world.getPlayers()) {
            if (!player.getMainHandStack().isEmpty() || !player.getOffHandStack().isEmpty()) continue;
            float amount = findHeat(player, client.world);
            if (amount > 0.0F) WARMTH.put(player.getUuid(), amount);
        }
    }

    public static float getWarmth(AbstractClientPlayerEntity player) {
        return WARMTH.getOrDefault(player.getUuid(), 0.0F);
    }

    private static float findHeat(AbstractClientPlayerEntity player, World world) {
        BlockPos origin = player.getBlockPos();
        Vec3d look = player.getRotationVec(1.0F).normalize();
        Vec3d body = new Vec3d(player.getX(), player.getY() + player.getHeight() * 0.65, player.getZ());
        double bestWarmth = 0.0;
        for (int x = -4; x <= 4; x++) for (int y = -4; y <= 4; y++) for (int z = -4; z <= 4; z++) {
            BlockPos pos = origin.add(x, y, z);
            BlockState state = world.getBlockState(pos);
            double range = heatRange(state);
            if (range <= 0.0) continue;
            Vec3d offset = Vec3d.ofCenter(pos).subtract(body);
            double distanceSquared = offset.lengthSquared();
            if (distanceSquared < 0.0001 || distanceSquared > range * range) continue;
            if (look.dotProduct(offset.normalize()) < WarmthConfig.facingDot) continue;
            double warmth = 1.0 - Math.sqrt(distanceSquared) / range;
            bestWarmth = Math.max(bestWarmth, warmth);
        }
        return MathHelper.clamp((float) bestWarmth * 1.35F, 0.0F, 1.0F);
    }

    private static double heatRange(BlockState state) {
        Block block = state.getBlock();
        if (block == Blocks.CAMPFIRE || block == Blocks.SOUL_CAMPFIRE)
            return state.get(CampfireBlock.LIT) ? WarmthConfig.campfire : 0.0;
        if (block == Blocks.FURNACE || block == Blocks.BLAST_FURNACE || block == Blocks.SMOKER)
            return state.get(AbstractFurnaceBlock.LIT) ? WarmthConfig.furnace : 0.0;
        if (block == Blocks.LAVA || block == Blocks.FIRE || block == Blocks.SOUL_FIRE)
            return WarmthConfig.lava;
        if (block == Blocks.MAGMA_BLOCK) return WarmthConfig.magma;
        if (isCandle(block)) return state.get(CandleBlock.LIT) ? WarmthConfig.candle : 0.0;
        if (block == Blocks.TORCH || block == Blocks.WALL_TORCH || block == Blocks.SOUL_TORCH
                || block == Blocks.SOUL_WALL_TORCH) return WarmthConfig.torch;
        if (block == Blocks.LANTERN || block == Blocks.SOUL_LANTERN) return WarmthConfig.lantern;
        return 0.0;
    }

    private static boolean isCandle(Block block) {
        return block == Blocks.CANDLE || block == Blocks.WHITE_CANDLE || block == Blocks.ORANGE_CANDLE
                || block == Blocks.MAGENTA_CANDLE || block == Blocks.LIGHT_BLUE_CANDLE
                || block == Blocks.YELLOW_CANDLE || block == Blocks.LIME_CANDLE
                || block == Blocks.PINK_CANDLE || block == Blocks.GRAY_CANDLE
                || block == Blocks.LIGHT_GRAY_CANDLE || block == Blocks.CYAN_CANDLE
                || block == Blocks.PURPLE_CANDLE || block == Blocks.BLUE_CANDLE
                || block == Blocks.BROWN_CANDLE || block == Blocks.GREEN_CANDLE
                || block == Blocks.RED_CANDLE || block == Blocks.BLACK_CANDLE;
    }
}
