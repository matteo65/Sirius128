## Test PractRand 0.96 - 64-bit Broad Campaign

PRNG: **Sirius128**  

**Report file:** [practrand_test_64.txt](https://github.com/matteo65/Sirius128/tree/main/test_practrand/practrand_test_64.txt)

Total PractRand reports: **200** (random seeds)  
Reports without anomalies: **91**  
Reports with anomalies: **109**  
Total Test Stages: **2200**  
Total Tests: **646200**  

### Anomaly Counting
|Anomaly|    #| Percentage|Min p-value|Max p-value|
|-------|-----|----------|---|---|
|unusual|157|0.0243%|4.0e-6|1 - 5.0e-5|
|mildly suspicious|10|0.0015%|2.7e-6|1 - 4.0e-5|
|suspicious|0|0%|-|-|
|very suspicious|0|0%|-|-|
|FAIL|0|0%|-|-|
|**Total**|**167**|**0.0258%**|-|-|

### Anomaly for Test Stage
|Test Stage|Unusual|Mildly Suspicious|Suspicious|Very Suspicious|FAIL|**Total**|
|----------|-------|-----------------|----------|---------------|----|---------|
|1 GB|13|0|0|0|0|**13**|
|2 GB|18|0|0|0|0|**18**|
|4 GB|10|1|0|0|0|**11**|
|8 GB|12|0|0|0|0|**12**|
|16 GB|14|1|0|0|0|**15**|
|32 GB|12|1|0|0|0|**13**|
|64 GB|15|1|0|0|0|**16**|
|128 GB|14|1|0|0|0|**15**|
|256 GB|21|3|0|0|0|**24**|
|512 GB|15|2|0|0|0|**17**|
|1 TB|13|0|0|0|0|**13**|
|**Total**|**157**|**10**|**0**|**0**|**0**|**167**|

### Anomaly Ranking
|Anomaly|    #|
|-------|-----|
|DC6-9x1Bytes-1|22|
|[Low1/64]DC6-9x1Bytes-1|19|
|[Low16/64]DC6-9x1Bytes-1|15|
|[Low4/64]DC6-9x1Bytes-1|13|
|[Low1/64]Gap-16:B|5|
|[Low1/64]BCFN(2+1,13-0U)|5|
|[Low16/64]Gap-16:A|5|
|FPF/16:cross|5|
|[Low4/64]FPF/16:cross|4|
|BCFN(2+1,13-0U)|4|
|[Low16/64]BCFN(2+2,13-0U)|4|
|[Low16/64]BCFN(2+0,13-0U)|4|
|[Low1/64]BCFN(2+2,13-0U)|3|
|[Low1/64]FPF/16:cross|3|
|[Low1/64]BCFN(2+0,13-4U)|3|
|Gap-16:A|3|
|[Low4/64]BCFN(2+0,13-0U)|3|
|[Low4/64]Gap-16:B|2|
|[Low16/64]FPF/16:cross|2|
|[Low1/64]Gap-16:A|2|
|[Low1/64]BCFN(2+0,13-0U)|2|
|[Low4/64]BCFN(2+0,13-3U)|2|
|[Low16/64]FPF/16:all|2|
|[Low16/64]BCFN(2+1,13-0U)|2|
|[Low16/64]BCFN(2+3,13-0U)|2|
|[Low4/64]BCFN(2+2,13-0U)|2|
|[Low1/64]mod3n(5):(0,9-0)|2|
|mod3n(5):(2,9-0)|2|
|BCFN(2+0,13-0U)|1|
|[Low16/64]BCFN(2+5,13-3U)|1|
|[Low4/64]Gap-16:A|1|
|[Low16/64]BCFN(2+2,13-1U)|1|
|[Low1/64]BCFN(2+2,13-4U)|1|
|mod3n(5):(0,9-0)|1|
|[Low1/64]mod3n(5):(1,9-0)|1|
|[Low4/64]BCFN(2+1,13-1U)|1|
|[Low4/64]BCFN(2+9,13-2U)|1|
|[Low16/64]mod3n(5):(2,9-0)|1|
|[Low4/64]BCFN(2+2,13-3U)|1|
|[Low4/64]BCFN(2+1,13-3U)|1|
|[Low16/64]Gap-16:B|1|
|[Low16/64]mod3n(5):(0,9-0)|1|
|[Low1/64]BDayS2(4,24)[63]|1|
|[Low1/64]BCFN(2+2,13-3U)|1|
|[Low1/64]BCFN(2+0,13-1U)|1|
|BCFN(2+3,13-1U)|1|
|[Low1/64]BCFN(2+4,13-1U)|1|
|[Low1/64]BCFN(2+6,13-7U)|1|
|[Low1/64]BCFN(2+2,13-5U)|1|
|[Low1/64]FPF/16:(3,14-0)|1|
|[Low4/64]BRank(12):score:1792|1|
|BDayS2(4,24)[60]|1|
|[Low1/64]FPF/16:all|1|
|**Total**|**167**|

### Top/Bottom p-value distribuition of anomalies
This table displays the breakdown of p-values ​​close to 1 (top) and close to 0 (bottom); in an ideal uniform distribution the values ​​should be equal.  
| Top   |Bottom|**Total**|
|-------|------|---------|
|93|74|**167**|
