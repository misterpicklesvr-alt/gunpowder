package me.craft.gunpowder;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.plugin.java.JavaPlugin;

public final class GunpowderPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        NamespacedKey key = new NamespacedKey(this, "gunpowder");
        ShapelessRecipe recipe = new ShapelessRecipe(key, new ItemStack(Material.GUNPOWDER, 1));
        recipe.addIngredient(Material.REDSTONE);
        recipe.addIngredient(Material.GLOWSTONE_DUST);
        Bukkit.addRecipe(recipe);
    }
}
