package com.cryokinesis;

import net.minecraftforge.fml.common.Mod; import org.slf4j.Logger; import com.mojang.logging.LogUtils;

@Mod(Cryokinesis.MOD_ID) public class Cryokinesis {

public static final String MOD_ID = "cryokinesis";
public static final Logger LOGGER = LogUtils.getLogger();

public Cryokinesis() {
    LOGGER.info("Cryokinesis is awakening...");
    LOGGER.info("The eternal winter begins!");
}


}
