package ww.linearsensitivity.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {

    @Shadow @Final private Minecraft minecraft;
    @Shadow private double accumulatedDX;
    @Shadow private double accumulatedDY;
// idk what i was doing here
//    @Overwrite
//    private void turnPlayer(double mousea) {
//        double sens = this.minecraft.options.sensitivity().get();
//        double xo = this.accumulatedDX * sens;
//        double yo = this.accumulatedDY * sens;
//        this.accumulatedDX = 0.0;
//        this.accumulatedDY = 0.0;
//
//        if (this.minecraft.player != null) {
//            this.minecraft.player.turn(xo, yo);
//        }
//    }

        @ModifyVariable(method = "turnPlayer(D)V", at = @At("STORE"), ordinal = 3)
        private double linearSens(double original) {
            return this.minecraft.options.sensitivity().get();
        }

}
