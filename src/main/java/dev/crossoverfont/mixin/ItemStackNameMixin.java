
package dev.crossoverfont.mixin;

import dev.crossoverfont.FontPreferences;
import dev.crossoverfont.FontStyle;
import dev.crossoverfont.FontTextTransformer;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackNameMixin {

    @Inject(method = "getName", at = @At("RETURN"), cancellable = true)
    private void crossoverfont$styleItemName(
            CallbackInfoReturnable<Text> cir) {

        FontStyle style = FontPreferences.getSelected();

        if (style == FontStyle.VANILLA) return;

        ItemStack stack = (ItemStack) (Object) this;

        if (!isSupportedItem(stack)) return;

        Text original = cir.getReturnValue();
        String originalText = original.getString();

        String transformed =
            FontTextTransformer.transform(originalText, style);

        if (!transformed.equals(originalText)) {
            cir.setReturnValue(
                Text.literal(transformed).setStyle(original.getStyle())
            );
        }
    }

    private static boolean isSupportedItem(ItemStack stack) {
        String id = Registries.ITEM.getId(stack.getItem()).getPath();

        return id.endsWith("_sword")
            || id.endsWith("_axe")
            || id.endsWith("_pickaxe")
            || id.endsWith("_spear")
            || id.equals("mace")
            || id.equals("trident")
            || id.equals("bow")
            || id.equals("crossbow");
    }
}
