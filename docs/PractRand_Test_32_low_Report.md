## Test PractRand 0.96 - 32-low-bit Broad Campaign

PRNG: **Sirius128**  

**Report file:** [practrand_test_32_low.txt](https://github.com/matteo65/Sirius128/tree/main/test_practrand/practrand_test_32_low.txt)

Total PractRand reports: **200** (random seeds)  
Reports without anomalies: **87**  
Reports with anomalies: **113**  
Total Test Stages: **2200**  
Total Tests: **498800**  

### Anomaly Counting
|Anomaly|    #| Percentage|Min p-value|Max p-value|
|-------|-----|----------|---|---|
|unusual|173|0.0347%|4.0e-6|1 - 5.3e-5|
|mildly suspicious|6|0.0012%|7.7e-6|1 - 5.5e-5|
|suspicious|0|0%|-|-|
|very suspicious|0|0%|-|-|
|FAIL|0|0%|-|-|
|**Total**|**179**|**0.0359%**|-|-|

### Anomaly for Test Stage
|Test Stage|Unusual|Mildly Suspicious|Suspicious|Very Suspicious|FAIL|**Total**|
|----------|-------|-----------------|----------|---------------|----|---------|
|1 GB|16|0|0|0|0|**16**|
|2 GB|18|1|0|0|0|**19**|
|4 GB|16|1|0|0|0|**17**|
|8 GB|11|1|0|0|0|**12**|
|16 GB|12|1|0|0|0|**13**|
|32 GB|16|0|0|0|0|**16**|
|64 GB|23|2|0|0|0|**25**|
|128 GB|14|0|0|0|0|**14**|
|256 GB|18|0|0|0|0|**18**|
|512 GB|14|0|0|0|0|**14**|
|1 TB|15|0|0|0|0|**15**|
|**Total**|**173**|**6**|**0**|**0**|**0**|**179**|

### Anomaly Ranking
|Anomaly|    #|
|-------|-----|
|[Low1/32]DC6-9x1Bytes-1|25|
|DC6-9x1Bytes-1|21|
|[Low8/32]DC6-9x1Bytes-1|20|
|[Low1/32]Gap-16:B|7|
|BCFN(2+0,13-0U)|6|
|BCFN(2+1,13-0U)|6|
|[Low1/32]BCFN(2+1,13-0U)|6|
|[Low8/32]FPF/16:all|5|
|[Low8/32]BCFN(2+0,13-0U)|5|
|FPF/16:cross|5|
|BCFN(2+2,13-0U)|4|
|[Low1/32]BCFN(2+0,13-0U)|4|
|Gap-16:A|4|
|[Low1/32]FPF/16:cross|4|
|[Low1/32]BCFN(2+0,13-4U)|3|
|[Low1/32]BCFN(2+2,13-0U)|3|
|Gap-16:B|3|
|[Low8/32]Gap-16:B|3|
|[Low8/32]Gap-16:A|3|
|[Low1/32]FPF/16:all|2|
|BCFN(2+3,13-0U)|2|
|[Low8/32]BCFN(2+2,13-2U)|2|
|[Low8/32]BCFN(2+1,13-0U)|2|
|[Low1/32]Gap-16:A|2|
|[Low1/32]mod3n(5):(0,9-0)|2|
|BCFN(2+1,13-1U)|2|
|[Low8/32]FPF/16:cross|2|
|[Low8/32]BCFN(2+0,13-1U)|2|
|FPF/16:all|2|
|[Low1/32]mod3n(5):(3,9-0)|1|
|mod3n(5):(1,9-0)|1|
|mod3n(5):(0,9-0)|1|
|[Low1/32]FPF/16:(3,14-0)|1|
|BCFN(2+5,13-0U)|1|
|BCFN(2+4,13-0U)|1|
|[Low1/32]BCFN(2+2,13-4U)|1|
|[Low1/32]mod3n(5):(1,9-0)|1|
|[Low8/32]BCFN(2+4,13-0U)|1|
|mod3n(5):(8,9-3)|1|
|[Low8/32]BDayS2(4,24)[51]|1|
|[Low8/32]BCFN(2+2,13-0U)|1|
|[Low8/32]BCFN(2+3,13-0U)|1|
|[Low8/32]BCFN(2+6,13-0U)|1|
|BCFN(2+3,13-1U)|1|
|BCFN(2+2,13-1U)|1|
|[Low1/32]BCFN(2+2,13-5U)|1|
|[Low1/32]BCFN(2+2,13-3U)|1|
|[Low1/32]BCFN(2+0,13-1U)|1|
|[Low1/32]BCFN(2+4,13-1U)|1|
|[Low1/32]BDayS2(4,24)[63]|1|
|mod3n(5):(10,9-2)|1|
|**Total**|**179**|

### Top/Bottom p-value distribuition of anomalies
This table displays the breakdown of p-values ​​close to 1 (top) and close to 0 (bottom); in an ideal uniform distribution the values ​​should be equal.  
| Top   |Bottom|**Total**|
|-------|------|---------|
|109|70|**179**|
