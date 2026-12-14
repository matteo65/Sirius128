# Sirius128 Pseudo-Random Number Generator
Sirius128 is a fast, robust pseudo-random number generator (PRNG) designed for high-performance applications, simulations, and games. 

```C
typedef struct {
	uint64_t x;
	uint64_t y;
} sirius128_state_t;

uint64_t sirius128(sirius128_state_t *state)
{
	state->x += 0xf39cc0605cedc835ull;
	state->y += 0x9e3779b97f4a7c15ull + (state->x < 0xf39cc0605cedc835ull);
	uint64_t z = 0x9e3779b97f4a7c15ull * (state->y ^ (state->y >> 17));
	z = (z << 32) | (z >> 32);
	return 0x9e3779b97f4a7c15ull * (state->x ^ z ^ (z >> 17));
}
```

## Features
**Non-Cryptographic**  
**Period**: $2^{128}$  
**State**: 128 bit  
**Output**: 64 bit  
**Seeds**: x, y: all 64-bit values

## SmokeRand v.0.52 Test
**Report directory:** [test_smokerand/](https://github.com/matteo65/Sirius128/tree/main/test_smokerand)

| #|  Seed x     |   Seed y      | Anomalies |
|--|-------------|---------------|-----------|
|01|12570431741764677984|18109999870835681536|16 bspace4_16d p = 5.11e-04 SUSPICIOUS<br>44 gap16_count0 p = 6.29e-04 SUSPICIOUS<br>60 maxoft_4d p = 1 - 4.41e-04 SUSPICIOUS|
|02|7722462851077995949|4713416788726569107| - |
|03|17066430439863443658|4653036680982729739|64 mod3 p = 5.65e-04 SUSPICIOUS|
|04|10344563869175057208|14820469007209225595| - |
|05|6703134233170835368|851508534309279589| - |
|06|532344095359676826|6837713571272279222| - |
|07|6420293946248115115|14322257799765893359| - |
|08|12085389951087524035|11041852200917887511| - |
|09|15092987220712969229|16192669804521487928|44 gap16_count0 p = 6.49e-05 SUSPICIOUS|
|10|4179517874969803133|4422841694060699953| - |
|11| 0 | 0 | - |
|12| 1 | 1 |47 hamming_ot_low1 p = 1 - 7.29e-05 SUSPICIOUS|
|13| 2 | 2 | - |
|14| 4 | 4 | - |
|15|0x5555555555555555|0x5555555555555555| - |
|16|0xAAAAAAAAAAAAAAAA|0xAAAAAAAAAAAAAAAA|39 collover2_20d p = 4.87e-04 SUSPICIOUS|
|17|0xFFFFFFFFFFFFFFFF|0xFFFFFFFFFFFFFFFF| - |

## TestU01 v.1.2.3 BigCrush
Number of session tests: **100**  
Number of BigCrush runs: **300**  
Number of TestU01 statistics: **48000**  
Number of failures: **0**  
Number of anomalies: **93**  
Number of anomalies expected: **96.0**  

**Report document:** [TestU01 - BigCrush Report](https://github.com/matteo65/Sirius128/tree/main/BIGCRUSH_REPORT.md)  
**Report directory:** [testu01_bigcrush/](https://github.com/matteo65/Sirius128/tree/main/testu01_bigcrush)

|Runs|high32|mid32|low32|**Total**|
|----|------|-----|-----|---------|
|With anomalies|30|21|32|**83**|
|Without anomalies|70|79|68|**217**|
|**Total**|**100**|**100**|**100**|**300**|

### Interval p-value distribution of anomalies
|p-value Interval|Found|**Expected**|
|----------------|-----|--------|
|[1.0e-4, 1.0e-3)|81|**86.4**|
|[1.0e-5, 1.0e-4)|12|**8.6**|
|[1.0e-6, 1.0e-5)|0|**0.9**|
|[1.0e-7, 1.0e-6)|0|**0.1**|
|[0,      1.0e-7)|0|**0.0**|
|**Total**       |**93**|**96.0**|

## Collision Count
Ten independent collision-counting runs were performed using different initial seeds. Exact collision counts were measured using **ColFinder**, an open-source tool developed specifically for large-scale PRNG collision analysis.

For **16 × 10^9** generated 64-bit values, the theoretical expected number of collisions is **6.94**. The observed average was **6.2** collisions, showing excellent agreement with the random-mapping model. Individual runs produced between 3 and 10 collisions, a range fully consistent with the expected Poisson distribution governing collision events in a 64-bit output space.

**Report directory:** [test_collision/](https://github.com/matteo65/Sirius128/tree/main/test_collision)  
**ColFinder repository:** [Colfinder](https://github.com/matteo65/colfinder)  

|#|  Seed x     |   Seed y      |# Collisions|
|--|------------|---------------|----|
|01|0           | 0             |5|
|02|1           | 1             |5|
|03|0xAAAAAAAAAAAAAAAA | 0xAAAAAAAAAAAAAAAA |7|
|04|0x5555555555555555 | 0x5555555555555555 |3|
|05|UINT64_MAX | UINT64_MAX |6|
|06|123456789  | 987654321  |6|
|07|0x0123456789ABCDEF | 0xFEDCBA9876543210 |8| 
|08|122333444455555 | 555554444333221 |9| 
|09|12812691690885789454 | 2513978961650573177 |3|
|10|135360732483323487 | 9243983136210913915 |10|
|  |                   |**AVERAGE**     |**6.2**|
