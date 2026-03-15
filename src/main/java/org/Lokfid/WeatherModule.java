package org.Lokfid;


import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.event.stage.Stage;
/**
 * Weather Changing Plugin
 *
 * @author Lokfid
 */
@SuppressWarnings("unused")
public class WeatherModule extends ToggleableModule {

	public static WeatherModule INSTANCE;

	public final EnumSetting<Weather> mode = new EnumSetting<>("Weather","Which weather do you want",Weather.Clear);
	public final NumberSetting<Float> gradient = new NumberSetting<>("Gradient", 0.0f, 0.0f, 1.0f).incremental(0.1f);
	public final BooleanSetting snow = new BooleanSetting("Snow", false);
	public final BooleanSetting hotBiomes = new BooleanSetting("InHotBiomes", false);
	public final BooleanSetting withBlocksAbove = new BooleanSetting("WithBlocksAbove", false);

	public boolean Snow;
	public float prev = -1;

	public WeatherModule() {
		super("Weather", "Weather Changing Plugin", ModuleCategory.WORLD);

		INSTANCE = this;

		
		//register settings
		this.registerSettings(
				this.mode,
				this.gradient.setVisibility(() -> mode.getValue() == Weather.Rain),
				this.snow.setVisibility(() -> mode.getValue() == Weather.Rain),
				this.hotBiomes.setVisibility(() -> mode.getValue() == Weather.Rain),
				this.withBlocksAbove.setVisibility(() -> mode.getValue() == Weather.Rain)
		);
	}

	@Subscribe(stage = Stage.ALL)
	private void onUpdate(EventUpdate event) {
		Snow = snow.getValue();
	}


	@Override
	public void onDisable() {
		Snow = false;
		prev = -1;
	}

	public enum Weather {Clear,Rain}

}
