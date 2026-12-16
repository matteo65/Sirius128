package org.sirius128;

import java.io.Serializable;
import java.util.random.RandomGenerator;

/**
 * Sirius128 - Pseudo Random Number Generator
 *
 * 64-bit output, 128-bit state.
 *
 * Copyright(C) 2026 Matteo Zapparoli - zapparoli.matteo@gmail.com
 *
 * SPDX-License-Identifier: Apache-2.0
 *
 * Implements RandomGenerator and Serializable.
 *
 * Requires Java 17 or later.
 *
 * Reference: https://github.com/matteo65/Sirius128
 */
public final class Sirius128Random implements RandomGenerator, Serializable {

    private static final long serialVersionUID = 1L;

	private long state_x;
	private long state_y;

    /**
     * Creates a generator with the specified seed.
     *
     * @param seed_x initial 64-bit state_x
     * @param seed_y initial 64-bit state_y
     */
	public Sirius128Random(long seed_x, long seed_y) {
		this.state_x = seed_x;
		this.state_y = seed_y;
	}

    /**
     * Generates the next 64-bit pseudorandom value.
     *
     * @return the next pseudorandom value
     */
	public long next() {
		state_x += 0xf39cc0605cedc835L;
		state_y += 0x9e3779b97f4a7c15L + ((state_x < 0xf39cc0605cedc835L) ? 1 : 0);
		long z = 0x9e3779b97f4a7c15L * (state_y ^ (state_y >>> 17));
		z = (z << 32) | (z >>> 32);
		return 0x9e3779b97f4a7c15L * (state_x ^ z ^ (z >>> 17));
	}

    /**
     * Returns the next pseudorandom long value.
     *
     * @return a pseudorandom long value
     */
    @Override
    public long nextLong() {
        return next();
    }

    /**
     * Returns the next pseudorandom int value.
     *
     * @return a pseudorandom int value
     */
    @Override
    public int nextInt() {
        return (int) (next() >>> 32);
    }

    /**
     * Returns the next pseudorandom boolean value.
     *
     * @return a pseudorandom boolean value
     */
    @Override
    public boolean nextBoolean() {
        return next() < 0;
    }

    /**
     * Returns a pseudorandom float in [0.0, 1.0).
     *
     * @return a pseudorandom float value
     */
    @Override
    public float nextFloat() {
        return (next() >>> 40) * 0x1.0p-24f;
    }

    /**
     * Returns a pseudorandom double in [0.0, 1.0).
     *
     * @return a pseudorandom double value
     */
    @Override
    public double nextDouble() {
        return (next() >>> 11) * 0x1.0p-53;
    }

}
