package dev.crossoverfont.mixin;

import dev.crossoverfont.FontPreferences;
import dev.crossoverfont.FontStyle;
import dev.crossoverfont.FontTextTransformer;
import net.minecraft.item.AxeItem;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MaceItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SpearItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.TridentItem;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackNameMixin {
    @Inject(method = "getName", at = @At("RETURN"), cancellable = true)
    private void crossoverfont$styleItemName(CallbackInfoReturnable<Text> cir) {
        FontStyle style = FontPreferences.getSelected();
        if (style == FontStyle.VANILLA) return;

        ItemStack stack = (ItemStack) (Object) this;
        if (!isSupportedItem(stack.getItem())) return;

        Text original = cir.getReturnValue();
        String transformed = FontTextTransformer.transform(original.getString(), style);
        if (!transformed.equals(original.getString())) {
            cir.setReturnValue(Text.literal(transformed).setStyle(original.getStyle()));
        }
    }

    private static boolean isSupportedItem(Item item) {
        return item instanceof SwordItem
            || item instanceof AxeItem
            || item instanceof BowItem
            || item instanceof CrossbowItem
            || item instanceof TridentItem
            || item instanceof MaceItem
            || item instanceof PickaxeItem
            || item instanceof SpearItem;
    }
}
