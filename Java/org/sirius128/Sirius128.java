package org.sirius128;

/**
 * Sirius128 - Pseudo Random Number Generator 64 bit output, 128 bit state
 * 
 * Copyright(C) 2026 Matteo Zapparoli - zapparoli.matteo@gmail.com
 * 
 * SPDX-License-Identifier: Apache-2.0
 * 
 * Minimalist implementation
 *
 * Reference: https://github.com/matteo65/Sirius128
 * 
 */

public class Sirius128 {
	
	private long state_x;
	private long state_y;
	
	public Sirius128(long seed_x, long seed_y) {
		this.state_x = seed_x;
		this.state_y = seed_y;
	}
	
	public long next() {
		state_x += 0xf39cc0605cedc835L;
		state_y += 0x9e3779b97f4a7c15L + ((state_x < 0xf39cc0605cedc835L) ? 1 : 0);
		long z = 0x9e3779b97f4a7c15L * (state_y ^ (state_y >>> 17));
		z = (z << 32) | (z >>> 32);
		return 0x9e3779b97f4a7c15L * (state_x ^ z ^ (z >>> 17));
	}

}
