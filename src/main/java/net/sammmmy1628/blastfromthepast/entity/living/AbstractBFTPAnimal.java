package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.Level;
import net.sammmmy1628.blastfromthepast.api.entity.animatable.AbstractAnimatableAnimal;

public abstract class AbstractBFTPAnimal extends AbstractAnimatableAnimal
{
	public AbstractBFTPAnimal(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
	}
}
