package net.sammmmy1628.blastfromthepast.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.sammmmy1628.blastfromthepast.entity.living.SnowdoEntity;

@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin {

    @Inject(method = "setupAnim*", at = @At("TAIL"))
    private void blastFromThePast$renderRaisedArms(LivingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        if (entity instanceof Player player) {
            if (player.getFirstPassenger() instanceof SnowdoEntity) {
                this.blastFromThePast$raiseArms(HumanoidModel.class.cast(this));
            }
        }
    }

    @Unique
    private void blastFromThePast$raiseArms(HumanoidModel<?> model) {
        model.rightArm.xRot = (float) Math.toRadians(-180.0F);
        model.leftArm.xRot = model.rightArm.xRot;
    }
}
