package pl.allypad.mixin;

import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.allypad.AllyPad;
import pl.allypad.PadMovement;

/** Gałka pada dokłada ruch do klawiatury, ale zawsze jako pełne „klawisze” (patrz {@link PadMovement}). */
@Mixin({class_743.class})
abstract class KeyboardInputMixin extends class_744 {
   @Inject(
      method = {"tick", "method_3129"},
      at = {@At("TAIL")},
      remap = false
   )
   private void allypad$movement(CallbackInfo ci) {
      class_241 pad = AllyPad.movement();
      if (pad.method_35587() == 0.0F) return;
      float x = this.field_55868.field_1343 + pad.field_1343;
      float y = this.field_55868.field_1342 + pad.field_1342;
      int[] dir = PadMovement.direction(x, y);
      float[] vec = PadMovement.vector(dir[0], dir[1]);
      this.field_55868 = new class_241(vec[0], vec[1]);
      class_10185 old = this.field_54155;
      this.field_54155 = new class_10185(dir[1] > 0, dir[1] < 0, dir[0] > 0, dir[0] < 0, old.comp_3163(), old.comp_3164(), old.comp_3165());
   }
}
