## Test PractRand 0.96 - 32-middle-bit Broad Campaign

PRNG: **Sirius128**  

**Report file:** [practrand_test_32_mid.txt](https://github.com/matteo65/Sirius128/tree/main/test_practrand/practrand_test_32_mid.txt)

Total PractRand reports: **200** (random seeds)  
Reports without anomalies: **88**  
Reports with anomalies: **112**  
Total Test Stages: **2200**  
Total Tests: **498800**  

### Anomaly Counting
|Anomaly|    #| Percentage|Min p-value|Max p-value|
|-------|-----|----------|---|---|
|unusual|172|0.0345%|3.1e-5|1 - 4.4e-5|
|mildly suspicious|4|0.0008%|8.1e-5|1 - 8.5e-5|
|suspicious|0|0%|-|-|
|very suspicious|0|0%|-|-|
|FAIL|0|0%|-|-|
|**Total**|**176**|**0.0353%**|-|-|

### Anomaly for Test Stage
|Test Stage|Unusual|Mildly Suspicious|Suspicious|Very Suspicious|FAIL|**Total**|
|----------|-------|-----------------|----------|---------------|----|---------|
|1 GB|21|1|0|0|0|**22**|
|2 GB|19|1|0|0|0|**20**|
|4 GB|15|0|0|0|0|**15**|
|8 GB|23|1|0|0|0|**24**|
|16 GB|14|0|0|0|0|**14**|
|32 GB|11|0|0|0|0|**11**|
|64 GB|19|0|0|0|0|**19**|
|128 GB|10|0|0|0|0|**10**|
|256 GB|19|1|0|0|0|**20**|
|512 GB|9|0|0|0|0|**9**|
|1 TB|12|0|0|0|0|**12**|
|**Total**|**172**|**4**|**0**|**0**|**0**|**176**|

### Anomaly Ranking
|Anomaly|    #|
|-------|-----|
|DC6-9x1Bytes-1|26|
|[Low8/32]DC6-9x1Bytes-1|22|
|[Low1/32]DC6-9x1Bytes-1|22|
|BCFN(2+1,13-0U)|8|
|[Low1/32]Gap-16:A|7|
|BCFN(2+0,13-0U)|6|
|[Low8/32]BCFN(2+0,13-0U)|6|
|[Low1/32]Gap-16:B|6|
|FPF/16:cross|5|
|Gap-16:B|4|
|[Low8/32]FPF/16:all|4|
|[Low8/32]BCFN(2+1,13-0U)|4|
|[Low8/32]BCFN(2+2,13-1U)|3|
|[Low1/32]FPF/16:cross|3|
|[Low8/32]BCFN(2+1,13-1U)|2|
|[Low1/32]FPF/16:all|2|
|[Low1/32]BCFN(2+0,13-2U)|2|
|[Low1/32]BCFN(2+0,13-0U)|2|
|[Low8/32]Gap-16:B|2|
|[Low1/32]BCFN(2+2,13-3U)|2|
|[Low1/32]BCFN(2+0,13-1U)|2|
|[Low1/32]BCFN(2+1,13-0U)|2|
|[Low8/32]BCFN(2+5,13-3U)|1|
|[Low8/32]BCFN(2+3,13-1U)|1|
|BRank(12):score:7680|1|
|[Low8/32]mod3n(5):(2,9-0)|1|
|BRank(12):score:4096|1|
|[Low1/32]BDayS2(4,24)[60]|1|
|BCFN(2+2,13-0U)|1|
|BCFN(2+5,13-0U)|1|
|BCFN(2+4,13-2U)|1|
|[Low8/32]mod3n(5):(3,9-0)|1|
|[Low1/32]BCFN(2+1,13-3U)|1|
|[Low1/32]BCFN(2+2,13-0U)|1|
|[Low1/32]BCFN(2+2,13-2U)|1|
|BRank(12):score:6144|1|
|[Low1/32]BCFN(2+6,13-0U)|1|
|[Low8/32]BCFN(2+0,13-2U)|1|
|Gap-16:A|1|
|[Low8/32]BCFN(2+3,13-0U)|1|
|[Low8/32]BCFN(2+2,13-2U)|1|
|[Low8/32]Gap-16:A|1|
|BRank(12):score:2560|1|
|[Low1/32]mod3n(5):(5,9-3)|1|
|BRank(12):score:5120|1|
|BRank(12):score:3584|1|
|BRank(12):score:10240|1|
|BCFN(2+1,13-1U)|1|
|[Low1/32]BCFN(2+0,13-3U)|1|
|[Low8/32]FPF/16:cross|1|
|[Low1/32]BCFN(2+2,13-1U)|1|
|[Low8/32]mod3n(5):(2,9-1)|1|
|[Low1/32]BCFN(2+5,13-4U)|1|
|[Low8/32]BCFN(2+1,13-2U)|1|
|BDayS2(4,24)[60]|1|
|[Low1/32]mod3n(5):(1,9-2)|1|
|**Total**|**176**|

### Top/Bottom p-value distribuition of anomalies
This table displays the breakdown of p-values ​​close to 1 (top) and close to 0 (bottom); in an ideal uniform distribution the values ​​should be equal.  
| Top   |Bottom|**Total**|
|-------|------|---------|
|82|94|**176**|
