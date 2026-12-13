package az.zovrax.warmth.mixin;

import az.zovrax.warmth.WarmthTracker;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
public abstract class PlayerEntityModelMixin {
    @Inject(method = "setAngles", at = @At("TAIL"))
    private void zovraxWarmth$poseHands(AbstractClientPlayerEntity player, float limbAngle,
                                        float limbDistance, float animationProgress,
                                        float headYaw, float headPitch, CallbackInfo ci) {
        float warmth = WarmthTracker.getWarmth(player);
        if (warmth <= 0.0F) return;
        PlayerEntityModel model = (PlayerEntityModel) (Object) this;
        Vec3d velocity = player.getVelocity();
        float yaw = player.getYaw() * ((float) Math.PI / 180.0F);
        float sideways = (float) (velocity.x * MathHelper.cos(yaw) + velocity.z * MathHelper.sin(yaw));
        float sway = MathHelper.clamp(sideways * 2.0F, -0.35F, 0.35F);
        float breath = MathHelper.sin(animationProgress * 0.12F) * 0.035F;
        model.rightArm.pitch = MathHelper.lerp(warmth, model.rightArm.pitch, -1.18F + breath);
        model.leftArm.pitch = MathHelper.lerp(warmth, model.leftArm.pitch, -1.18F - breath);
        model.rightArm.yaw = MathHelper.lerp(warmth, model.rightArm.yaw, -0.20F + sway);
        model.leftArm.yaw = MathHelper.lerp(warmth, model.leftArm.yaw, 0.20F + sway);
        model.rightArm.roll = MathHelper.lerp(warmth, model.rightArm.roll, 0.28F + sway * 0.25F);
        model.leftArm.roll = MathHelper.lerp(warmth, model.leftArm.roll, -0.28F + sway * 0.25F);
    }
}
