package com.bewitchment.api.event;

import com.bewitchment.machine.CauldronTile;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;

/**
 * Fired whenever an event involving the witches cauldron occurs
 *
 * <p>If a method utilizes this {@link Event} as its parameter, the method will receive every child
 * event of this class.<br>
 */
public class WitchesCauldronEvent extends Event {
    private final CauldronTile cauldron;
    private final Level world;

    public WitchesCauldronEvent(CauldronTile cauldron, Level world) {
        this.cauldron = cauldron;
        this.world = world;
    }

    public CauldronTile getCauldron() {
        return cauldron;
    }

    public Level getWorld() {
        return world;
    }

    /**
     * CreatePotionEvent is fired whenever a potion is about to be created and bottled.
     *
     * <p>When canceled, no potion will be created and the cauldron will not be drained.
     */
    @Cancelable
    public static class CreatePotionEvent extends WitchesCauldronEvent {
        private Player user;
        private int bottles;
        private boolean boosted;
        private boolean allowHigher;

        public CreatePotionEvent(CauldronTile cauldron, Player user, int bottles, boolean boosted) {
            super(cauldron, cauldron == null ? null : cauldron.getLevel());
            this.user = user;
            this.bottles = bottles;
            this.boosted = boosted;
            this.allowHigher = false;
        }

        public Player getUser() {
            return user;
        }

        public void setUser(Player user) {
            this.user = user;
        }

        public int getBottles() {
            return bottles;
        }

        public void setBottles(int bottles) {
            this.bottles = bottles;
        }

        public boolean isBoosted() {
            return boosted;
        }

        public void setBoosted(boolean boosted) {
            this.boosted = boosted;
        }

        public boolean allowsHigher() {
            return allowHigher;
        }

        public void setAllowHigher(boolean allowHigher) {
            this.allowHigher = allowHigher;
        }
    }

    /**
     * PotionCreatedEvent is fired AFTER the potion to be created is determined.
     *
     * <p>When canceled, no potion will be created.
     */
    @Cancelable
    public static class PotionCreatedEvent extends WitchesCauldronEvent {
        private Player user;
        private int bottles;
        private ItemStack potionStack;

        public PotionCreatedEvent(
                CauldronTile cauldron, Player user, int bottles, ItemStack potionStack) {
            super(cauldron, cauldron == null ? null : cauldron.getLevel());
            this.user = user;
            this.bottles = bottles;
            this.potionStack = potionStack;
        }

        public Player getUser() {
            return user;
        }

        public void setUser(Player user) {
            this.user = user;
        }

        public int getBottles() {
            return bottles;
        }

        public void setBottles(int bottles) {
            this.bottles = bottles;
        }

        public ItemStack getPotionStack() {
            return potionStack;
        }

        public void setPotionStack(ItemStack potionStack) {
            this.potionStack = potionStack;
        }
    }
}
