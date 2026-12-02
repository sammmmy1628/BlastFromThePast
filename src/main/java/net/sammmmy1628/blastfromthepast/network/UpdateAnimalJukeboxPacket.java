package net.sammmmy1628.blastfromthepast.network;

import java.util.UUID;
import java.util.function.Supplier;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;
import net.sammmmy1628.blastfromthepast.api.util.CommonUtil;
import net.sammmmy1628.blastfromthepast.entity.AbstractBFTPAnimal;

public class UpdateAnimalJukeboxPacket 
{
	private final UUID entityUUID;
	private final boolean isJukebox;

	public UpdateAnimalJukeboxPacket(UUID uuid, boolean isJukebox) 
	{
		this.entityUUID = uuid;
		this.isJukebox = isJukebox;
	}

	public static UpdateAnimalJukeboxPacket read(FriendlyByteBuf buf)
	{
		return new UpdateAnimalJukeboxPacket(buf.readUUID(), buf.readBoolean());
	}

	public void write(FriendlyByteBuf buf)
	{
		buf.writeUUID(this.entityUUID);
		buf.writeBoolean(this.isJukebox);
	}

	public static boolean handle(UpdateAnimalJukeboxPacket message, Supplier<NetworkEvent.Context> supplier)
	{
		CommonUtil.handlePacket(supplier, LogicalSide.SERVER, ctx -> 
		{
			ServerPlayer sender = ctx.getSender();
			Entity entity = CommonUtil.getEntityByUUID(sender.level, message.entityUUID);
			if(entity instanceof AbstractBFTPAnimal animal) 
			{
				animal.setJukebox(message.isJukebox);
				animal.getNavigation().stop();
			}
		});
		return true;
	}
}
