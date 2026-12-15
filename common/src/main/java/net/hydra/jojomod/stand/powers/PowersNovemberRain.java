package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

public class PowersNovemberRain extends NewDashPreset {
    private int rainMode = 1;
    public boolean isNovemberRainSummoned = false;
    
    public PowersNovemberRain(LivingEntity self) {
        super(self);
    }
    @Override public boolean isWip(){return true;}
    @Override public Component ifWipListDevStatus(){ return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.YELLOW);}
    @Override public Component ifWipListDev(){ return Component.literal("A Trans-fem duck").withStyle(ChatFormatting.AQUA);}
    public boolean canSummonStandAsEntity(){
        return false;
    }
    public int storedRainCount = 0
    @Override
    public boolean rendersPlayer(){
        return true;
    }
        @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        switch (rainmode) {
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
        if (!invincibleState){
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
        if (rainMode == 1){
            rainMode = 2;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.november_rain.heavy_rain").withStyle(ChatFormatting.AQUA), true);}
        }else if (rainMode == 2){
            rainMode = 3;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.november_rain.piercing_rain").withStyle(ChatFormatting.AQUA), true);}
        }else if (rainMode == 3){
            rainMode = 4;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.november_rain.shattering_rain").withStyle(ChatFormatting.AQUA), true);}
        }
        else if (rainMode == 4){
            rainMode = 1;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.november_rain.no_rain").withStyle(ChatFormatting.AQUA), true);}
        }
    }
    public void summonNovemberRain() {
        if (isNovemberRainSummoned === true){
            isNovemberRainSummoned = false 
        }else if (isNovemberRainSummoned === false){
            isNovemberRainSummoned = false
        }
    }
    public void rainStoreClient(){
        if (storedRainCount > 10){
            
        }else{
            StoredRainCount + 1
        }
    }
    public void rainReleaseClient(){
        storedRainCount = 0
    }


}
