package net.sammmmy1628.blastfromthepast.api.entity.traveling;

public interface ITraveling
{
	//default value of RandomStrollGoal
	default int getRadiusX(TravelState state)
	{
		return 10;
	}

	//default value of RandomStrollGoal
	default int getRadiusY(TravelState state)
	{
		return 7;
	}

	//default value of RandomStrollGoal
	default int getInterval(TravelState state)
	{
		return 120;
	}
	
	default float getTurnX(TravelState state)
	{
		//default value of Dolphin
		if(state == TravelState.SWIM)
		{
			return 85.0F;
		}
		//default value of FlyingMoveControl;
		if(state == TravelState.FLY)
		{
			return 10.0F;
		}
		//default value of RandomStrollGoal
		return 0.0F;
	}

	default float getTurnY(TravelState state)
	{
		//default value of Dolphin
		if(state == TravelState.SWIM)
		{
			return 10.0F;
		}
		//default value of RandomStrollGoal
		return 90.0F;
	}
	
	default float getSpeedModifier(TravelState state)
	{
		if(!state.isGround())
		{
			return 0.1F;
		}
		return 1.0F;
	}
	
	//don't reset while flying or swimming;
	default boolean resetXRotOnTick()
	{
		return this.getTravelState() == TravelState.WALK;
	}

	default TravelState getTravelState()
	{
		switch(this.getTravelType())
		{
		case LAND:
			return TravelState.WALK;
		case WATER:
			return TravelState.SWIM;
		case AIR:
			return TravelState.FLY;
		}
		return TravelState.WALK;
	}
	
	default TravelType getTravelType()
	{
		return TravelType.LAND;
	}
	
	public static enum TravelType
	{
		LAND,
		WATER,
		AIR
	}
	
	public static enum TravelState
	{
		WALK(true),
		SWIM(false),
		FLY(false);
		
		private final boolean isGround;
		
		private TravelState(boolean isGround)
		{
			this.isGround = isGround;
		}
		
		public boolean isGround()
		{
			return this.isGround;
		}
	}
}
