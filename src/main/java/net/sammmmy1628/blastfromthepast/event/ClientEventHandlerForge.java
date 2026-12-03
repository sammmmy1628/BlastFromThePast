package net.sammmmy1628.blastfromthepast.event;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.api.client.renderer.RiderRenderer;
import net.sammmmy1628.blastfromthepast.api.entity.CameraShakeEntity;
import net.sammmmy1628.blastfromthepast.entity.living.SnowdoEntity;
import net.sammmmy1628.blastfromthepast.network.BFTPNetwork;
import net.sammmmy1628.blastfromthepast.network.DismountPayload;

@Mod.EventBusSubscriber(modid = BlastFromThePast.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientEventHandlerForge
{
	@SubscribeEvent
	public static void onRenderLivingPre(RenderLivingEvent.Pre<?, ?> event)
	{
		RiderRenderer.render(event);
	}
	
    @SubscribeEvent
    public static void onComputeCameraAngles(ViewportEvent.ComputeCameraAngles event) 
    {
    	CameraShakeEntity.cameraShake(event);
    }
    
    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (mc.options.keyShift.consumeClick()) {
            if (!mc.player.getPassengers().isEmpty()) {
                if (mc.player.getFirstPassenger() instanceof SnowdoEntity snowdo) {
                    snowdo.stopRiding();
                    BFTPNetwork.sendToServer(new DismountPayload(snowdo.getId()));
                }
            }
        }
    }
}
