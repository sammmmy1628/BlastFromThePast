package net.sammmmy1628.blastfromthepast.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class BFTPConfig 
{
	public static final ForgeConfigSpec CONFIG_SPEC = build();

    public static ForgeConfigSpec build() 
    {
    	ForgeConfigSpec.Builder config = new ForgeConfigSpec.Builder();
    	
    	config.push("Client");
        config.pop();
        
    	config.push("Common");
        config.pop();
        
        return config.build();
    }
}
