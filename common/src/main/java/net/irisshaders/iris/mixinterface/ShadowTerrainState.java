package net.irisshaders.iris.mixinterface;

/** Shadow-only section work must drain through Sodium's regular budgeted builder. */
public interface ShadowTerrainState {
	int iris$getPendingShadowTerrainTasks();
}
