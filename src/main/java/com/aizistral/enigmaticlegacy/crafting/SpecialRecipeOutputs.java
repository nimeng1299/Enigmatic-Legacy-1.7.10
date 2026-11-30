package com.aizistral.enigmaticlegacy.crafting;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.aizistral.enigmaticlegacy.config.OmniconfigHandler;
import com.aizistral.omniconfig.wrappers.Omniconfig;

/**
 * Compatibility shim for {@code IRecipe#getRecipeOutput()} of the custom recipes
 * that compute their result from the crafting grid contents.
 * <p>
 * Those recipes cannot name a static output, so they return {@code null} - which is
 * what vanilla expects and never contradicts, since {@code CraftingManager}
 * only ever calls {@code matches} and {@code getCraftingResult}. Third-party recipe
 * indexers are less forgiving: OK Core (bundled with GT New Horizons 2.9) walks the
 * whole recipe list in {@code FMLServerAboutToStartEvent} and dereferences the output
 * of every entry, so the world fails to load and the player is silently dropped back
 * to the main menu.
 * <p>
 * When {@code NonNullSpecialRecipeOutput} is enabled, the affected recipes report a
 * representative - if not strictly accurate - item instead, so such indexers have
 * something to work with. The real result is still produced by {@code getCraftingResult}
 * and is never affected by this option.
 */
public final class SpecialRecipeOutputs {

    private SpecialRecipeOutputs() {
        // NO-OP
    }

    /**
     * Whether the compatibility output should be reported at all.
     */
    public static boolean enabled() {
        Omniconfig.BooleanParameter option = OmniconfigHandler.nonNullSpecialRecipeOutput;

        // The option is read at runtime, so it is normally always available; guard anyway
        // since recipe classes may be touched before the config is initialized.
        return option != null && option.getValue();
    }

    /**
     * Returns a fresh stack of the given item, or {@code null} if the compatibility
     * output is disabled or the item is not registered (yet).
     * <p>
     * A copy is returned on purpose: indexers are free to mutate whatever they get.
     */
    public static ItemStack of(Item item) {
        if (item == null || !SpecialRecipeOutputs.enabled()) return null;

        return new ItemStack(item);
    }

    /**
     * Same as {@link #of(Item)}, but for recipes that already have a stack to report.
     */
    public static ItemStack of(ItemStack stack) {
        if (stack == null || stack.getItem() == null || !SpecialRecipeOutputs.enabled()) return null;

        return stack.copy();
    }

}
