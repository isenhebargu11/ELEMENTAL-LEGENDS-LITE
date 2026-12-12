
package com.reden.elementallegends;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ElementalLegendsLite
        implements ModInitializer {

    public static final String MOD_ID =
            "elemental_legends_lite";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info(
            "ELEMENTAL LEGENDS LITE READY!"
        );

        LOGGER.info(
            "DIVINE EMPEROR is awakening..."
        );
    }
}
