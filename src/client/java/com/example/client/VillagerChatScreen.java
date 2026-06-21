
package com.example.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.npc.villager.Villager;

import java.util.ArrayList;
import java.util.List;

public class VillagerChatScreen extends Screen {
    private final Villager villager;
    private EditBox inputField;

    private final List<ChatMessage> messages = new ArrayList<>();

    private record ChatMessage(String text, boolean isPlayer) {}

    public VillagerChatScreen(Villager villager) {
        super(Component.literal("Chat with Villager"));
        this.villager = villager;
        
        this.messages.add(new ChatMessage("Hmm. (How can I help you?)", false));
    }

    @Override
    protected void init() {
        super.init();
        
        int centerX = this.width / 2;
        int bottomY = this.height - 40;

        this.inputField = new EditBox(this.font, centerX - 100, bottomY, 160, 20, Component.literal("Chat"));
        this.addRenderableWidget(this.inputField);

        this.addRenderableWidget(Button.builder(Component.literal("Send"), button -> {
            String text = this.inputField.getValue();
            if (!text.isBlank()) {
                this.messages.add(new ChatMessage(text, true));
                
                // mock response
                String mockResponse = "You just said: '" + text + "'. Hmm.";
                this.messages.add(new ChatMessage(mockResponse, false));

                this.inputField.setValue("");
            }
        }).bounds(centerX + 65, bottomY, 40, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        
        graphics.centeredText(this.font, this.title, this.width / 2, 20, 0xFFFFFFFF);
        
        int startY = this.height - 70;
        
        for (int i = this.messages.size() - 1; i >= 0; i--) {
            ChatMessage msg = this.messages.get(i);
            
            int textWidth = this.font.width(msg.text());
            int bubbleWidth = textWidth + 10;
            int bubbleHeight = 16;
            
            if (startY - bubbleHeight < 35) {
                break;
            }
            
            int x;
            int bubbleColor;
            
            if (msg.isPlayer()) {
                x = (this.width / 2) + 100 - bubbleWidth;
                bubbleColor = 0xFF0B93F6;
            } else {
                x = (this.width / 2) - 100;
                bubbleColor = 0xFF555555;
            }
            
            graphics.fill(x, startY, x + bubbleWidth, startY + bubbleHeight, bubbleColor);
            
            graphics.text(this.font, Component.literal(msg.text()), x + 5, startY + 4, 0xFFFFFFFF);
            
            startY -= (bubbleHeight + 4);
        }
    }
    
    @Override
    public boolean isPauseScreen() {
        return false;
    }
}