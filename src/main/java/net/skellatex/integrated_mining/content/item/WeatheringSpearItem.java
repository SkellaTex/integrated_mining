package net.skellatex.integrated_mining.content.item;

import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import com.teamabnormals.caverns_and_chasms.common.item.copper.WeatheringCopperItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.WeatheringCopper;

public class WeatheringSpearItem extends SpearItem implements WeatheringCopperItem {
    private final WeatheringCopper.WeatherState weatherState;

    public WeatheringSpearItem(WeatheringCopper.WeatherState weatherState, Tier tier, float attackDuration, float damageMultiplier, float delay, float dismountTime, float dismountThreshold, float knockbackTime, float knockbackThreshold, float damageTime, float damageThreshold, Properties properties) {
        super(tier,0.85F, 0.82F, 0.65F, 4.0F, 9.0F, 8.25F, 5.1F, 12.5F, 4.6F, properties);
        this.weatherState = weatherState;
    }

    @Override
    public WeatheringCopper.WeatherState getAge() {
        return this.weatherState;
    }
}
