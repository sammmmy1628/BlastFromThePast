package net.sammmmy1628.blastfromthepast.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;

public class BFTPEntityTypeTags 
{
	public static final TagKey<EntityType<?>> COLDFISH_PREDATORS = create("coldfish_predators");
	
	public static TagKey<EntityType<?>> create(String name) 
	{
		return TagKey.create(Registries.ENTITY_TYPE, BlastFromThePast.location(name));
	}
}
