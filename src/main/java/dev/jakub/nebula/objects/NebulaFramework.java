package dev.jakub.nebula.objects;

import dev.jakub.nebula.exceptions.FrameworkNotConfiguredException;
import dev.jakub.nebula.implementations.InventoryAnimationImpl;
import dev.jakub.nebula.implementations.InventoryBuilderImpl;
import dev.jakub.nebula.implementations.TitleAnimationImpl;
import dev.jakub.nebula.interfaces.InventoryAnimation;
import dev.jakub.nebula.interfaces.InventoryBuilder;
import dev.jakub.nebula.interfaces.TitleAnimation;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

/**
 * A class to init the Framework and start animations and inventories
 */
public class NebulaFramework {

    @Getter
    private static Plugin plugin;

    /**
     * Has to be initialized once
     * @param main the plugin
     */
    public NebulaFramework(Plugin main){
        plugin = main;
    }


    /**
     * Used to init Listeners
     * @param listener the listener
     */
    public static void initListener(Listener listener) {
        if (plugin == null) throw new FrameworkNotConfiguredException("FrameWork is not configured use new NebulaFramework(plugin)");

        Bukkit.getPluginManager().registerEvents(listener, plugin);
    }


    /**
     * Gets the builder
     * @return a fresh new builder
     */
    public static InventoryBuilder builder(){
        return new InventoryBuilderImpl();
    }

    /**
     * Used to create an inventory animation
     * @param builder the builder of the animation
     * @return the Animation to use
     */
    public static InventoryAnimation invAnimation(InventoryBuilder builder){
        return new InventoryAnimationImpl(builder, plugin);
    }

    /**
     * Used to create a title animation
     * @param builder the builder of the animation
     * @return the Animation to use
     */
    public static TitleAnimation titleAnimation(InventoryBuilder builder){
        return new TitleAnimationImpl(builder, plugin);
    }

}