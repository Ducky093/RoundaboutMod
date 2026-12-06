package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

public class PowersNovemberRain extends NewDashPreset {
    public int rainMode = 1;
    public PowersNovemberRain(LivingEntity self) {
        super(self);
    }
    public boolean canSummonStandAsEntity(){
        return false;
    }
    @Override
    public boolean rendersPlayer(){
        return true;
    }
    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_1_NORMAL, SKILL_1_CROUCH -> {
                rainModeSwap();
            }
            case SKILL_2_NORMAL -> {
                summonNovemberRainClient();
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
    public void summonNovemberRainClient() {}
    public void rainStoreClient(){}
    public void rainReleaseClient(){}


}
