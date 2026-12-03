package sex.ultrio.kubejscuisine;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(KubeJSCuisine.MODID)
public class KubeJSCuisine {
    public static final String MODID = "kubejscuisine";
    public static final Logger LOGGER = LogUtils.getLogger();

    public KubeJSCuisine(IEventBus modEventBus, ModContainer modContainer) {

    }
}
