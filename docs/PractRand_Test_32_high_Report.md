## Test PractRand 0.96 - 32-high-bit Broad Campaign

PRNG: **Sirius128**  

**Report file:** [practrand_test_32_high.txt](https://github.com/matteo65/Sirius128/tree/main/test_practrand/practrand_test_32_high.txt)

Total PractRand reports: **200** (random seeds)  
Reports without anomalies: **89**  
Reports with anomalies: **111**  
Total Test Stages: **2200**  
Total Tests: **498800**  

### Anomaly Counting
|Anomaly|    #| Percentage|Min p-value|Max p-value|
|-------|-----|----------|---|---|
|unusual|150|0.0301%|1.4e-5|1 - 6.9e-5|
|mildly suspicious|11|0.0022%|1.2e-4|1 - 9.7e-6|
|suspicious|0|0%|-|-|
|very suspicious|0|0%|-|-|
|FAIL|0|0%|-|-|
|**Total**|**161**|**0.0323%**|-|-|

### Anomaly for Test Stage
|Test Stage|Unusual|Mildly Suspicious|Suspicious|Very Suspicious|FAIL|**Total**|
|----------|-------|-----------------|----------|---------------|----|---------|
|1 GB|18|1|0|0|0|**19**|
|2 GB|12|1|0|0|0|**13**|
|4 GB|16|1|0|0|0|**17**|
|8 GB|12|1|0|0|0|**13**|
|16 GB|10|0|0|0|0|**10**|
|32 GB|18|0|0|0|0|**18**|
|64 GB|13|3|0|0|0|**16**|
|128 GB|17|0|0|0|0|**17**|
|256 GB|12|0|0|0|0|**12**|
|512 GB|10|1|0|0|0|**11**|
|1 TB|12|3|0|0|0|**15**|
|**Total**|**150**|**11**|**0**|**0**|**0**|**161**|

### Anomaly Ranking
|Anomaly|    #|
|-------|-----|
|[Low8/32]DC6-9x1Bytes-1|21|
|DC6-9x1Bytes-1|19|
|[Low1/32]DC6-9x1Bytes-1|16|
|Gap-16:B|10|
|[Low1/32]Gap-16:B|8|
|Gap-16:A|7|
|[Low8/32]BCFN(2+0,13-0U)|6|
|[Low1/32]Gap-16:A|6|
|[Low1/32]BCFN(2+0,13-0U)|4|
|BCFN(2+0,13-0U)|3|
|[Low1/32]BCFN(2+1,13-1U)|3|
|[Low8/32]Gap-16:B|3|
|[Low1/32]FPF/16:cross|3|
|[Low8/32]Gap-16:A|3|
|[Low1/32]BCFN(2+0,13-1U)|3|
|FPF/16:all|3|
|[Low8/32]BCFN(2+1,13-1U)|2|
|[Low1/32]FPF/16:all|2|
|[Low1/32]BCFN(2+1,13-3U)|2|
|[Low1/32]BCFN(2+2,13-0U)|2|
|[Low8/32]FPF/16:all|2|
|[Low8/32]BCFN(2+3,13-0U)|2|
|FPF/16:cross|2|
|[Low8/32]FPF/16:cross|2|
|[Low1/32]BCFN(2+1,13-0U)|2|
|mod3n(5):(2,9-0)|2|
|[Low8/32]BCFN(2+3,13-3U)|1|
|mod3n(5):(1,9-0)|1|
|BCFN(2+2,13-0U)|1|
|BCFN(2+1,13-0U)|1|
|[Low1/32]BCFN(2+0,13-4U)|1|
|[Low1/32]BCFN(2+2,13-4U)|1|
|[Low1/32]mod3n(5):(3,9-3)|1|
|[Low1/32]BDayS2(4,24)[45]|1|
|[Low8/32]BRank(12):score:1792|1|
|[Low1/32]BCFN(2+4,13-0U)|1|
|[Low8/32]BRank(12):score:2048|1|
|[Low1/32]BCFN(2+9,13-7U)|1|
|[Low1/32]BCFN(2+7,13-3U)|1|
|[Low1/32]mod3n(5):(4,9-4)|1|
|[Low8/32]BCFN(2+0,13-2U)|1|
|[Low8/32]BCFN(2+2,13-0U)|1|
|[Low8/32]BCFN(2+5,13-0U)|1|
|[Low8/32]BCFN(2+1,13-0U)|1|
|FPF/16:(1,14-0)|1|
|[Low1/32]mod3n(5):(0,9-0)|1|
|[Low8/32]BRank(12):score:2560|1|
|BCFN(2+4,13-1U)|1|
|[Low8/32]mod3n(5):(2,9-1)|1|
|**Total**|**161**|

### Top/Bottom p-value distribuition of anomalies
This table displays the breakdown of p-values ​​close to 1 (top) and close to 0 (bottom); in an ideal uniform distribution the values ​​should be equal.  
| Top   |Bottom|**Total**|
|-------|------|---------|
|85|76|**161**|
