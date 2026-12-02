package net.sammmmy1628.blastfromthepast.api.client.renderer;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.client.event.RenderLivingEvent;

//alex's cave method;
public class RiderRenderer 
{
    public static final List<UUID> BLOCKED = new ArrayList<>();
	
    public static void block(Entity entity)
    {
    	BLOCKED.add(entity.getUUID());
    }
    
    public static void release(Entity entity)
    {
    	BLOCKED.remove(entity.getUUID());
    }
    
    public static boolean blocked(Entity entity)
    {
    	return BLOCKED.contains(entity.getUUID());
    }
    
	public static void render(RenderLivingEvent.Pre<?, ?> event)
	{
		LivingEntity entity = event.getEntity();
		if(blocked(entity)) 
		{
			if(!isFirstPersonPlayer(entity)) 
			{
				event.setCanceled(true);
            }
			release(entity);
        }
	}
	
	public static boolean isFirstPersonPlayer(Entity entity)
	{
		Minecraft minecraft = Minecraft.getInstance();
		return entity.equals(minecraft.cameraEntity) && minecraft.options.getCameraType().isFirstPerson();
	}
}
