package ru.obabok.dropall.mixin;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.obabok.dropall.DropAllModuleInit;
import ru.obabok.oui.util.TranslationHelper;
import ru.obabok.oui.widget.button.OButtonWidget;

@Mixin(AbstractContainerScreen.class)
public abstract class DropAllButtonMixin<T extends AbstractContainerMenu> extends Screen {

	@Shadow
	@Final
	protected T menu;

	@Shadow
	protected int leftPos;

	@Shadow
	protected int topPos;

	@Shadow
	protected abstract void slotClicked(Slot slot, int slotId, int buttonNum, ContainerInput containerInput);

	protected DropAllButtonMixin(Component title) {
		super(title);
	}

	@Inject(method = "init", at = @At("RETURN"))
	private void addDropAllButton(CallbackInfo ci) {
		if (!DropAllModuleInit.config.DropAll.enabled) return;

		addRenderableWidget(OButtonWidget.builder(Component.literal("\uD83D\uDDD1"))
				.pos(leftPos - 25, topPos)
				.size(15, 15)
				.withTooltip(TranslationHelper.translateOrGet("drop_all.button"))
				.onMouseClick(_ -> dropAllItems())
				.build());
	}

	private void dropAllItems() {
		for (Slot slot : menu.slots) {
			if (slot.container instanceof Inventory || slot.getItem().isEmpty()) continue;
			slotClicked(slot, slot.index, 1, ContainerInput.THROW);
		}
	}
}