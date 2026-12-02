package net.sammmmy1628.blastfromthepast.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.Level;
import net.sammmmy1628.blastfromthepast.api.entity.AbstractAnimatableAnimal;
import net.sammmmy1628.blastfromthepast.network.BFTPNetwork;
import net.sammmmy1628.blastfromthepast.network.UpdateAnimalJukeboxPacket;

public abstract class AbstractBFTPAnimal extends AbstractAnimatableAnimal
{
	private static final EntityDataAccessor<Boolean> IS_JUKEBOX = SynchedEntityData.defineId(AbstractBFTPAnimal.class, EntityDataSerializers.BOOLEAN);

	public AbstractBFTPAnimal(EntityType<? extends TamableAnimal> pEntityType, Level pLevel) 
	{
		super(pEntityType, pLevel);
	}
	
    @Override
    protected void defineSynchedData()
    {
    	super.defineSynchedData();
    	this.entityData.define(IS_JUKEBOX, false);
    }
    
    @Override
    public void setRecordPlayingNearby(BlockPos pJukebox, boolean pPartyParrot) 
    {
    	BFTPNetwork.sendToServer(new UpdateAnimalJukeboxPacket(this.getUUID(), pPartyParrot));
    }
    
    public void onEat(BlockPos pos)
    {
    	
    }
	
    public void setJukebox(boolean value)
    {
    	this.entityData.set(IS_JUKEBOX, value);
    }
    
    public boolean isJukebox()
    {
    	return this.entityData.get(IS_JUKEBOX);
    }
}