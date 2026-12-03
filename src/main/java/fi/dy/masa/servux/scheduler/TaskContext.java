package fi.dy.masa.servux.scheduler;

import javax.annotation.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public class TaskContext
{
	private final MinecraftServer server;
	private final ServerLevel level;
	private final @Nullable ServerPlayer player;
	/** Where to sort chunks from when there is no player, e.g. for a console run. */
	private final BlockPos fallbackPos;
	private final String name;
	private final long startTime;
	private final TaskFeedbackListener listener;
	private final @Nullable Runnable whenDone;

	public TaskContext(MinecraftServer server, ServerLevel level, ServerPlayer player, String name, long startTime)
	{
		this(server, level, player, name, startTime, null);
	}

	public TaskContext(MinecraftServer server, ServerLevel level, ServerPlayer player, String name, long startTime, @Nullable Runnable whenDone)
	{
		this(server, level, player, BlockPos.ZERO, name, startTime, whenDone);
	}

	/**
	 * @param player      the requesting player, or null for a non-player source such as the console
	 * @param fallbackPos the position chunks are sorted from when there is no player
	 */
	public TaskContext(MinecraftServer server, ServerLevel level, @Nullable ServerPlayer player, BlockPos fallbackPos,
	                   String name, long startTime, @Nullable Runnable whenDone)
	{
		this.server = server;
		this.level = level;
		this.player = player;
		this.fallbackPos = fallbackPos;
		this.name = name;
		this.startTime = startTime;
		this.listener = new TaskFeedbackListener();
		this.whenDone = whenDone;
	}

	public MinecraftServer server()
	{
		return this.server;
	}

	public ServerLevel level()
	{
		return this.level;
	}

	/** The requesting player, or null when the task was started by a non-player source. */
	public @Nullable ServerPlayer player()
	{
		return this.player;
	}

	/** The position to work outwards from: the player while they are online, else the fallback. */
	public BlockPos referencePosition()
	{
		return this.player != null && !this.player.isRemoved() ? this.player.blockPosition() : this.fallbackPos;
	}

	public String name()
	{
		return this.name;
	}

	public long startTime()
	{
		return this.startTime;
	}

	public TaskFeedbackListener listener()
	{
		return this.listener;
	}

	public @Nullable Runnable whenDone()
	{
		return this.whenDone;
	}
}
