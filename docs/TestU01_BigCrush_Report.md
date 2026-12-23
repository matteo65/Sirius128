## TestU01 BigCrush Report
PRNG: **Sirius128**  

Number of session tests: **100** (random seeds)  
Number of big_crush runs: **300**  
Number of TestU01 statistics: **48000**  
Number of failures: **0**  
Number of anomalies: **93**  
Number of anomalies expected: **96.0**  

**Report directory:** [testu01_bigcrush/](https://github.com/matteo65/Sirius128/tree/main/testu01_bigcrush)

|Runs|high32|mid32|low32|**Total**|
|----|------|-----|-----|---------|
|With anomalies|30|21|32|**83**|
|Without anomalies|70|79|68|**217**|
|**Total**|**100**|**100**|**100**|**300**|

### Details of anomalies for each session test
| Test | high32 | mid32 | low32 |
|------|--------|--------|--------|
|00|-|-|-|
|01|30 CouponCollector, r = 0 (3.1e-4)|-|-|
|02|106 AutoCor, d=3, r=27 (0.9994)|99 HammingIndep, L=1200, r=0 (2.3e-4)|25 ClosePairs mNP2S, t = 16 (0.9999)|
|03|-|-|-|
|04|32 CouponCollector, r = 20 (0.9996)|-|22 ClosePairs mNP2, t = 3 (1 - 6.5e-5)|
|05|-|-|-|
|06|-|-|-|
|07|-|-|-|
|08|-|-|82 LempelZiv, r = 0 (0.9996)|
|09|-|-|-|
|10|-|78 RandomWalk1 C (L=10000, r=0) (1.3e-4)|-|
|11|-|44 CollisionPermut, r = 0 (0.9998)|-|
|12|-|-|-|
|13|-|74 RandomWalk1 J (L=50, r=0) (4.3e-5)|-|
|14|-|3 CollisionOver, t = 2 (0.9997)|40 Permutation, t = 3 (1.2e-4);<br>60 WeightDistrib, r = 20 (0.9998)|
|15|-|-|-|
|16|-|-|40 Permutation, t = 3 (8.0e-4)|
|17|58 AppearanceSpacings, r = 27 (0.9995)|24 ClosePairs mNP2, t = 9 (1.1e-4)|-|
|18|-|-|-|
|19|-|-|10 CollisionOver, t = 14 (0.9992)|
|20|-|-|-|
|21|-|-|-|
|22|24 ClosePairs mNP2S, t = 9 (0.9998)|-|22 ClosePairs NP, t = 3 (0.9997);<br>101 Run of bits, r = 0 (9.1e-4)|
|23|-|-|-|
|24|61 WeightDistrib, r = 28 (0.9997)|-|-|
|25|12 CollisionOver, t = 21 (4.1e-4)|-|-|
|26|-|-|-|
|27|-|-|-|
|28|77 RandomWalk1 R (L=1000, r=20) (5.0e-4)|-|-|
|29|-|-|12 CollisionOver, t = 21 (4.5e-4);<br>67 MatrixRank, L=30, r=26 (0.9991)|
|30|-|-|10 CollisionOver, t = 14 (0.9994)|
|31|-|-|-|
|32|14 BirthdaySpacings, t = 3 (7.1e-4)|-|-|
|33|-|-|26 SimpPoker, r = 0 (0.9992)|
|34|-|-|-|
|35|84 Fourier3, r = 0 (0.9994)|-|77 RandomWalk1 J (L=1000, r=20) (0.9990)|
|36|-|11 CollisionOver, t = 21 (0.9992)|-|
|37|-|-|-|
|38|-|-|-|
|39|-|-|-|
|40|-|-|-|
|41|-|-|-|
|42|101 Run of bits, r = 0 (9.2e-4)|100 HammingIndep, L=1200, r=25 (0.9991)|-|
|43|-|56 SampleCorr, k = 2 (0.9995)|-|
|44|-|-|-|
|45|-|-|-|
|46|16 BirthdaySpacings, t = 7 (7.8e-4)|13 BirthdaySpacings, t = 2 (0.9996)|-|
|47|-|-|86 LongestHeadRun, r = 0 (1.4e-4)|
|48|-|-|-|
|49|55 SampleCorr, k = 1 (5.2e-5)|-|-|
|50|92 HammingCorr, L = 30 (4.5e-4)|-|11 CollisionOver, t = 21 (0.9995)|
|51|-|-|-|
|52|-|-|-|
|53|-|-|-|
|54|-|-|-|
|55|-|-|-|
|56|-|-|-|
|57|-|-|-|
|58|-|-|103 AutoCor, d=1, r=0 (2.7e-4)|
|59|74 RandomWalk1 C (L=50, r=0) (4.6e-5)|-|-|
|60|-|-|77 RandomWalk1 R (L=1000, r=20) (0.9998)|
|61|-|-|-|
|62|-|-|9 CollisionOver, t = 14 (2.5e-4)|
|63|-|34 Gap, r = 0 (6.2e-4)|-|
|64|-|22 ClosePairs mNP, t = 3 (7.0e-4)|37 Gap, r = 20 (4.5e-4)|
|65|-|-|-|
|66|17 BirthdaySpacings, t = 7 (0.9997);<br>52 SampleProd, t = 24 (1.4e-4)|78 RandomWalk1 C (L=10000, r=0) (0.9990)|-|
|67|-|-|-|
|68|22 ClosePairs mNP, t = 3 (6.9e-4)|-|-|
|69|-|-|43 Permutation, t = 10 (3.2e-4);<br>76 RandomWalk1 M (L=1000, r=0) (0.9992)|
|70|24 ClosePairs mNP2, t = 9 (0.9993);<br>76 RandomWalk1 M (L=1000, r=0) (2.9e-4)|-|32 CouponCollector, r = 20 (0.9997)|
|71|74 RandomWalk1 R (L=50, r=0) (0.9999)|-|-|
|72|-|-|-|
|73|14 BirthdaySpacings, t = 3 (2.3e-4)|8 CollisionOver, t = 7 (1.9e-4)|9 CollisionOver, t = 14 (5.0e-4)|
|74|12 CollisionOver, t = 21 (0.9996);<br>76 RandomWalk1 J (L=1000, r=0) (7.9e-4)|-|-|
|75|-|-|-|
|76|46 MaxOft AD, t = 8 (0.9991)|96 HammingIndep, L=30, r=27 (0.9990)|11 CollisionOver, t = 21 (9.4e-4)|
|77|-|-|52 SampleProd, t = 24 (4.8e-5);<br>76 RandomWalk1 M (L=1000, r=0) (1 - 9.2e-5)|
|78|23 ClosePairs mNP2S, t = 5 (4.6e-4)|23 ClosePairs mNP, t = 5 (0.9992)|83 LempelZiv, r = 15 (0.9998)|
|79|-|-|-|
|80|-|57 AppearanceSpacings, r = 0 (4.2e-4)|-|
|81|-|-|-|
|82|-|-|100 HammingIndep, L=1200, r=25 (7.3e-4)|
|83|24 ClosePairs mNP2S, t = 9 (0.9995)|-|-|
|84|75 RandomWalk1 R (L=50, r=25) (0.9997)|-|-|
|85|-|-|11 CollisionOver, t = 21 (1.0e-4)|
|86|-|69 MatrixRank, L=1000, r=26 (0.9993)|-|
|87|-|-|12 CollisionOver, t = 21 (1.3e-5)|
|88|-|72 Savir2 (0.9992)|-|
|89|-|-|-|
|90|69 MatrixRank, L=1000, r=26 (0.9995)|74 RandomWalk1 J (L=50, r=0) (0.9991)|-|
|91|-|-|-|
|92|24 ClosePairs mNP2S, t = 9 (0.9998)|-|56 SampleCorr, k = 2 (5.3e-5);<br>75 RandomWalk1 C (L=50, r=25) (0.9997)|
|93|75 RandomWalk1 C (L=50, r=25) (0.9993)|79 RandomWalk1 C (L=10000, r=15) (0.9995);<br>104 AutoCor, d=3, r=0 (0.9991)|-|
|94|-|-|11 CollisionOver, t = 21 (8.3e-5)|
|95|79 RandomWalk1 C (L=10000, r=15) (2.4e-4)|-|11 CollisionOver, t = 21 (0.9999)|
|96|-|-|78 RandomWalk1 J (L=10000, r=0) (8.8e-4)|
|97|-|-|12 CollisionOver, t = 21 (0.9994)|
|98|76 RandomWalk1 J (L=1000, r=0) (7.5e-4)|-|-|
|99|-|-|12 CollisionOver, t = 21 (1.7e-4)|

### Ranking by frequency of anomalies
|Anomaly|high32|mid32|low32|
|-------|------|-----|-----|
|12 CollisionOver, t = 21|2|0|4|
|11 CollisionOver, t = 21|0|1|5|
|24 ClosePairs mNP2, t = 9|4|1|0|
|76 RandomWalk1 M (L=1000, r=0)|3|0|2|
|22 ClosePairs mNP2, t = 3|1|1|2|
|74 RandomWalk1 J (L=50, r=0)|2|2|0|
|78 RandomWalk1 C (L=10000, r=0)|0|2|1|
|77 RandomWalk1 R (L=1000, r=20)|1|0|2|
|75 RandomWalk1 R (L=50, r=25)|2|0|1|
|32 CouponCollector, r = 20|1|0|1|
|40 Permutation, t = 3|0|0|2|
|10 CollisionOver, t = 14|0|0|2|
|101 Run of bits, r = 0|1|0|1|
|14 BirthdaySpacings, t = 3|2|0|0|
|100 HammingIndep, L=1200, r=25|0|1|1|
|56 SampleCorr, k = 2|0|1|1|
|9 CollisionOver, t = 14|0|0|2|
|52 SampleProd, t = 24|1|0|1|
|23 ClosePairs mNP2S, t = 5|1|1|0|
|69 MatrixRank, L=1000, r=26|1|1|0|
|79 RandomWalk1 C (L=10000, r=15)|1|1|0|
|30 CouponCollector, r = 0|1|0|0|
|106 AutoCor, d=3, r=27|1|0|0|
|99 HammingIndep, L=1200, r=0|0|1|0|
|25 ClosePairs mNP2S, t = 16|0|0|1|
|82 LempelZiv, r = 0|0|0|1|
|44 CollisionPermut, r = 0|0|1|0|
|3 CollisionOver, t = 2|0|1|0|
|60 WeightDistrib, r = 20|0|0|1|
|58 AppearanceSpacings, r = 27|1|0|0|
|61 WeightDistrib, r = 28|1|0|0|
|67 MatrixRank, L=30, r=26|0|0|1|
|26 SimpPoker, r = 0|0|0|1|
|84 Fourier3, r = 0|1|0|0|
|16 BirthdaySpacings, t = 7|1|0|0|
|13 BirthdaySpacings, t = 2|0|1|0|
|86 LongestHeadRun, r = 0|0|0|1|
|55 SampleCorr, k = 1|1|0|0|
|92 HammingCorr, L = 30|1|0|0|
|103 AutoCor, d=1, r=0|0|0|1|
|34 Gap, r = 0|0|1|0|
|37 Gap, r = 20|0|0|1|
|17 BirthdaySpacings, t = 7|1|0|0|
|43 Permutation, t = 10|0|0|1|
|8 CollisionOver, t = 7|0|1|0|
|46 MaxOft AD, t = 8|1|0|0|
|96 HammingIndep, L=30, r=27|0|1|0|
|83 LempelZiv, r = 15|0|0|1|
|57 AppearanceSpacings, r = 0|0|1|0|
|72 Savir2|0|1|0|
|104 AutoCor, d=3, r=0|0|1|0|
|**Total**|**33**|**22**|**38**|
|**Expected**|**32.0**|**32.0**|**32.0**|

### Interval p-value distribution
|p-value Interval|Found|**Expected**|
|----------------|-----|--------|
|[1.0e-4, 1.0e-3)|81|**86.4**|
|[1.0e-5, 1.0e-4)|12|**8.6**|
|[1.0e-6, 1.0e-5)|0|**0.9**|
|[1.0e-7, 1.0e-6)|0|**0.1**|
|[0,      1.0e-7)|0|**0.0**|
|**Total**       |**93**|**96.0**|

### Top/Bottom p-value distribuition
This table displays the breakdown of p-values ​​close to 1 (top) and close to 0 (bottom); in an ideal uniform distribution the values ​​should be equal.  
|    |high32 | mid32 | low32 |**Total**|
|----|-------|-------|-------|---------|
|Top |16|14|19|**49**|
|Bottom|17|8|19|**44**|
|**Total**|**33**|**22**|**38**|**93**|

### Statistical of p-values
|    |high32 | mid32 | low32 |
|----|-------|-------|-------|
|Top Average|0.9995|0.9993|0.9996|
|Top Max Value|0.9999|0.9998|1 - 6.5e-5|
|Top Min Value|0.9991|0.9990|0.9990|
|Top Standard Deviation|0.000837|0.000954|0.001302|
|Bottom Average|4.57e-4|3.05e-4|3.8e-4|
|Bottom Max Value|9.2e-4|7.0e-4|9.4e-4|
|Bottom Min Value|4.6e-5|4.3e-5|1.3e-5|
|Bottom Standard Deviation|0.001104|0.000652|0.001374|
