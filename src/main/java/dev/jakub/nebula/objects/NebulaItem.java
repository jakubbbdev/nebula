package dev.jakub.nebula.objects;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * Represents a smart wrapper for an ItemStack with additional functionality.
 */
public class NebulaItem {

    @Getter
    @Setter
    private ItemStack item;

    @Getter
    private final BiConsumer<InventoryClickEvent, NebulaItem> consumer;

    /**
     * Constructs a new NebulaItem with the given ItemStack and event consumer.
     * @param item the ItemStack to wrap
     * @param consumer the event consumer to handle click events
     */
    public NebulaItem(ItemStack item, BiConsumer<InventoryClickEvent, NebulaItem> consumer) {
        this.item = item;
        this.consumer = consumer;
    }

    /**
     * Gets a new NebulaItem from the given ItemStack and event consumer.
     * @param item the ItemStack to wrap
     * @param consumer the event consumer to handle click events
     * @return the new NebulaItem instance
     */
    @Contract(value = "_, _ -> new", pure = true)
    public static @NotNull NebulaItem get(ItemStack item, BiConsumer<InventoryClickEvent, NebulaItem> consumer) {
        return new NebulaItem(item, consumer);
    }

    /**
     * Gets a new NebulaItem from the given ItemStack.
     * @param item the ItemStack to wrap
     * @return the new NebulaItem instance with an empty event consumer
     */
    @Contract(value = "_ -> new", pure = true)
    public static @NotNull NebulaItem get(ItemStack item) {
        return new NebulaItem(item, (event, i) -> {} );
    }

    /**
     * Gets a new NebulaItem from the given Material and event consumer.
     * @param material the Material to create the ItemStack from
     * @param consumer the event consumer to handle click events
     * @return the new NebulaItem instance
     */
    @Contract("_, _ -> new")
    public static @NotNull NebulaItem get(Material material, BiConsumer<InventoryClickEvent, NebulaItem> consumer) {
        return new NebulaItem(new ItemStack(material), consumer);
    }

    /**
     * Gets a new NebulaItem from the given Material.
     * @param material the Material to create the ItemStack from
     * @return the new NebulaItem instance with an empty event consumer
     */
    @Contract("_ -> new")
    public static @NotNull NebulaItem get(Material material) {
        return new NebulaItem(new ItemStack(material), (event, item) -> {});
    }

    /**
     * Sets the type of the inner ItemStack.
     * @param type the new Material type to set
     */
    public void setType(Material type){
        this.item.setType(type);
    }

    /**
     * Clones the NebulaItem to a new instance.
     * @return the cloned NebulaItem instance
     */
    public NebulaItem clone(){
        return new NebulaItem(item.clone(), consumer);
    }
}