package org.exmple.hitboxenhanced.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class HitboxenhancedScreen extends Screen {
    private static final Component TITLE_TEXT = Component.literal("Config Whitelist Entity Categories");
    private static final Component SEARCH_HINT = Component.literal("Search entity id").withStyle(EditBox.SEARCH_HINT_STYLE);
    private static final int SEARCH_WIDTH = 260;
    private static final int LIST_TOP = 56;
    private static final int FOOTER_HEIGHT = 36;

    @Nullable
    private final Screen parent;
    private EditBox searchBox;
    private EntityToggleList entityToggleList;

    public HitboxenhancedScreen(@Nullable Screen parent) {
        super(TITLE_TEXT);
        this.parent = parent;
    }

    @Override
    protected void init() {
        int searchX = this.width / 2 - SEARCH_WIDTH / 2;
        this.searchBox = new EditBox(this.font, searchX, 28, SEARCH_WIDTH, 20, this.searchBox, SEARCH_HINT);
        this.searchBox.setHint(SEARCH_HINT);
        this.searchBox.setTextColor(-1);
        this.searchBox.setTextColorUneditable(-1);

        int listHeight = this.height - LIST_TOP - FOOTER_HEIGHT;
        this.entityToggleList = this.addRenderableWidget(new EntityToggleList(listHeight));
        this.searchBox.setResponder(this.entityToggleList::updateSearch);
        this.addRenderableWidget(this.searchBox);

        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
            .bounds(this.width / 2 - 100, this.height - 27, 200, 20)
            .build());

        this.entityToggleList.updateSearch(this.searchBox.getValue());
        this.setInitialFocus(this.searchBox);
    }

    @Override
    public void onClose() {
        if (this.parent != null) {
            this.minecraft.setScreen(this.parent);
        } else {
            this.minecraft.setScreen(null);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderTransparentBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, TITLE_TEXT, this.width / 2, 10, -1);
    }

    class EntityToggleList extends ContainerObjectSelectionList<EntityToggleList.EntityToggleEntry> {
        private static final int ITEM_HEIGHT = 20;

        EntityToggleList(int listHeight) {
            super(HitboxenhancedScreen.this.minecraft, HitboxenhancedScreen.this.width, listHeight, LIST_TOP, ITEM_HEIGHT);
        }

        @Override
        public int getRowWidth() {
            return Math.max(260, Math.min(360, HitboxenhancedScreen.this.width - 40));
        }

        @Override
        protected int scrollBarX() {
            return this.getX() + this.getWidth() - 6;
        }

        void updateSearch(String query) {
            this.clearEntries();
            String normalizedQuery = query.toLowerCase(Locale.ROOT);

            for (Map.Entry<EntityType<?>, Boolean> entry : HitboxISpToggles.getEntityWhitelistSnapshot().entrySet()) {
                Identifier entityId = BuiltInRegistries.ENTITY_TYPE.getKey(entry.getKey());
                String idText = entityId.toString();
                if (normalizedQuery.isEmpty() || idText.toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                    this.addEntry(new EntityToggleEntry(entry.getKey(), idText));
                }
            }

            this.refreshScrollAmount();
        }

        class EntityToggleEntry extends ContainerObjectSelectionList.Entry<EntityToggleEntry> {
            private static final int BUTTON_WIDTH = 72;

            private final EntityType<?> entityType;
            private final String entityId;
            private final List<AbstractWidget> children = new ArrayList<>();
            private final Button enableButton;
            private final Button disableButton;

            EntityToggleEntry(EntityType<?> entityType, String entityId) {
                this.entityType = entityType;
                this.entityId = entityId;

                this.enableButton = Button.builder(Component.literal("Enable"), button -> {
                    HitboxISpToggles.setEntityTypeIspEnabled(this.entityType, true);
                    this.refreshButtons();
                }).width(BUTTON_WIDTH).build();

                this.disableButton = Button.builder(Component.literal("Disable"), button -> {
                    HitboxISpToggles.setEntityTypeIspEnabled(this.entityType, false);
                    this.refreshButtons();
                }).width(BUTTON_WIDTH).build();

                this.children.add(this.enableButton);
                this.children.add(this.disableButton);
                this.refreshButtons();
            }

            private void refreshButtons() {
                boolean enabled = HitboxISpToggles.isEntityTypeIspEnabled(this.entityType);
                this.enableButton.active = !enabled;
                this.disableButton.active = enabled;
            }

            @Override
            public void renderContent(GuiGraphics guiGraphics, int mouseX, int mouseY, boolean hovered, float partialTick) {
                int x = this.getContentX();
                int y = this.getContentY();
                guiGraphics.drawString(HitboxenhancedScreen.this.font, this.entityId, x, y + 6, -1);

                int right = x + this.getContentWidth();
                int disableX = right - this.disableButton.getWidth();
                int enableX = disableX - 4 - this.enableButton.getWidth();

                this.enableButton.setX(enableX);
                this.enableButton.setY(y);
                this.disableButton.setX(disableX);
                this.disableButton.setY(y);

                this.enableButton.render(guiGraphics, mouseX, mouseY, partialTick);
                this.disableButton.render(guiGraphics, mouseX, mouseY, partialTick);
            }

            @Override
            public List<? extends GuiEventListener> children() {
                return this.children;
            }

            @Override
            public List<? extends NarratableEntry> narratables() {
                return this.children;
            }
        }
    }
}

