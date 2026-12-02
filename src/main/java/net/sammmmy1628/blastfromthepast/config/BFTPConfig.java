package net.sammmmy1628.blastfromthepast.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class BFTPConfig 
{
	public static final ForgeConfigSpec CONFIG_SPEC = build();

	public static ForgeConfigSpec.BooleanValue cameraShakes;
	
    public static ForgeConfigSpec build() 
    {
    	ForgeConfigSpec.Builder config = new ForgeConfigSpec.Builder();
    	
    	config.push("Client Settings");
    	cameraShakes = config.comment("whether camera shaking effects should be enabled in various situations.").define("cameraShakes", true);
        config.pop();
        
    	config.push("Common Settings");
        config.pop();
        
        return config.build();
    }
}
