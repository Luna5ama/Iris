package net.irisshaders.iris.compat.sodium;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.function.Predicate;

public final class ShadowTaskQueue {
	private ShadowTaskQueue() {}

	/** Mirror active shadow tasks without consuming their retained source queue or changing priority. */
	public static <T> void appendMissing(ArrayDeque<T> destination, Iterable<T> shadow, Predicate<T> active) {
		var seen = Collections.newSetFromMap(new IdentityHashMap<T, Boolean>());
		seen.addAll(destination);
		for (T task : shadow) if (active.test(task) && seen.add(task)) destination.addLast(task);
	}
}
