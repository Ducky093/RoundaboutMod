package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

public class PowersNovemberRain extends NewDashPreset {
    // variables
    public int novRainMode = 1;
    public boolean isNovemberRainSummoned = false;
        public int storedRainCount = 0;
    public PowersNovemberRain(LivingEntity self) {
        super(self);
    }
    // wip stuff
    @Override public boolean isWip(){return true;}
    @Override public Component ifWipListDevStatus(){ return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.YELLOW);}
    @Override public Component ifWipListDev(){ return Component.literal("A Trans-fem duck").withStyle(ChatFormatting.AQUA);}

    @Override
    public boolean canSummonStandAsEntity(){
        return false;
    }
    public void renderIcons(GuiGraphics context, int x, int y) {
        switch (novRainMode) {
            case 1 ->{
                setSkillIcon(context, x, y, 1, StandIcons.GROUND_STANCE, PowerIndex.SKILL_1);
            }
            case 2 ->{
                setSkillIcon(context, x, y, 1, StandIcons.NEUTRAL_STANCE, PowerIndex.SKILL_1);
            }
            case 3 ->{
                setSkillIcon(context, x, y, 1, StandIcons.KNOCKBACK_STANCE, PowerIndex.SKILL_1);
            }
            case 4 ->{
                setSkillIcon(context, x, y, 1, StandIcons.REDSTONE_STANCE, PowerIndex.SKILL_1);
            }
        }
        if (!isNovemberRainSummoned){
            setSkillIcon(context,x,y,2, StandIcons.TOGGLE_INVINCIBILITY, PowerIndex.SKILL_2);
        } else{
            setSkillIcon(context,x,y,2, StandIcons.DETOGGLE_INVINCIBILITY, PowerIndex.SKILL_2);
        }

        setSkillIcon(context,x,y,3,StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        super.renderIcons(context, x, y);

    }
    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_1_NORMAL, SKILL_1_CROUCH -> {
                rainModeSwap();
            }
            case SKILL_2_NORMAL -> {
                summonNovemberRain();
            }
            case SKILL_2_CROUCH -> {
                rainStoreClient();
            }
            case SKILL_3_NORMAL-> {
                dash();
            }
            case SKILL_3_CROUCH-> {
                rainReleaseClient();
            }
        }
    }
    // Changes what rain mode you have selected
    public void rainModeSwap(){
        if (novRainMode == 1){
            novRainMode = 2;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.november_rain.heavy_rain").withStyle(ChatFormatting.AQUA), true);}
        }else if (novRainMode == 2){
            novRainMode = 3;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.november_rain.piercing_rain").withStyle(ChatFormatting.AQUA), true);}
        }else if (novRainMode == 3){
            novRainMode = 4;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.november_rain.shattering_rain").withStyle(ChatFormatting.AQUA), true);}
        }
        else if (novRainMode == 4){
            novRainMode = 1;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.november_rain.no_rain").withStyle(ChatFormatting.AQUA), true);}
        }
    }
    public void summonNovemberRain() {
        if (isNovemberRainSummoned == true){
            isNovemberRainSummoned = false ;
        }else {isNovemberRainSummoned = true;}
    }
    public void rainStoreClient(){
        if (storedRainCount > 10){
        }
    }
    public void rainReleaseClient(){
        storedRainCount = 0;
    }

    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = com.google.common.collect.Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 80, 0, "ability.roundabout.nov_rain_swap_rain_mode",
                "instruction.roundabout.press_skill", StandIcons.SWITCH_STANCE, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 99, 0, "ability.roundabout.nov_rain_rain_store",
                "instruction.roundabout.press_skill_crouch", StandIcons.GROUND_STANCE,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 118, 0, "ability.roundabout.nov_rain_rain_release",
                "instruction.roundabout.press_skill_crouch", StandIcons.NEUTRAL_STANCE,3,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 99, 0, "ability.roundabout.nov_rain_summon",
                "instruction.roundabout.press_skill", StandIcons.TOGGLE_INVINCIBILITY,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 80, 0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypass));
        return $$1;
    }
}
