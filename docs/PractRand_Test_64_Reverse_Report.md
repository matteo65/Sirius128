## Test PractRand 0.96 - 64-bit reverse Broad Campaign

PRNG: **Sirius128**  

**Report file:** [practrand_test_64_reverse.txt](https://github.com/matteo65/Sirius128/tree/main/test_practrand/practrand_test_64_reverse.txt)  

Total PractRand reports: **200** (random seeds)  
Reports without anomalies: **82**  
Reports with anomalies: **118**  
Total Test Stages: **2200**  
Total Tests: **646200**  

### Anomaly Counting
|Anomaly|    #| Percentage|Min p-value|Max p-value|
|-------|-----|----------|---|---|
|unusual|172|0.0266%|4.4e-6|1 - 3.7e-5|
|mildly suspicious|5|0.0008%|3.7e-5|1 - 3.1e-5|
|suspicious|1|0.0002%|1.8e-6|1.8e-6|
|very suspicious|0|0%|-|-|
|FAIL|0|0%|-|-|
|**Total**|**178**|**0.0275%**|-|-|

### Anomaly for Test Stage
|Test Stage|Unusual|Mildly Suspicious|Suspicious|Very Suspicious|FAIL|**Total**|
|----------|-------|-----------------|----------|---------------|----|---------|
|1 GB|23|0|0|0|0|**23**|
|2 GB|7|0|1|0|0|**8**|
|4 GB|13|1|0|0|0|**14**|
|8 GB|16|1|0|0|0|**17**|
|16 GB|22|0|0|0|0|**22**|
|32 GB|15|0|0|0|0|**15**|
|64 GB|16|0|0|0|0|**16**|
|128 GB|18|0|0|0|0|**18**|
|256 GB|10|1|0|0|0|**11**|
|512 GB|17|1|0|0|0|**18**|
|1 TB|15|1|0|0|0|**16**|
|**Total**|**172**|**5**|**1**|**0**|**0**|**178**|

### Anomaly Ranking
|Anomaly|    #|
|-------|-----|
|DC6-9x1Bytes-1|15|
|[Low1/64]DC6-9x1Bytes-1|14|
|[Low4/64]DC6-9x1Bytes-1|13|
|[Low16/64]DC6-9x1Bytes-1|12|
|[Low16/64]BCFN(2+2,13-0U)|8|
|[Low16/64]BCFN(2+1,13-0U)|7|
|[Low1/64]Gap-16:A|6|
|Gap-16:A|6|
|[Low4/64]FPF/16:all|5|
|[Low16/64]Gap-16:B|5|
|[Low1/64]Gap-16:B|4|
|BCFN(2+1,13-0U)|4|
|[Low16/64]FPF/16:all|4|
|[Low16/64]BCFN(2+0,13-0U)|4|
|[Low4/64]Gap-16:A|3|
|[Low1/64]BCFN(2+0,13-0U)|3|
|[Low4/64]BCFN(2+0,13-1U)|3|
|[Low4/64]BCFN(2+0,13-0U)|3|
|[Low4/64]BCFN(2+2,13-0U)|3|
|FPF/16:cross|3|
|[Low1/64]FPF/16:all|3|
|[Low4/64]Gap-16:B|2|
|[Low4/64]FPF/16:cross|2|
|[Low16/64]FPF/16:cross|2|
|[Low1/64]FPF/16:cross|2|
|[Low4/64]BCFN(2+0,13-3U)|2|
|[Low16/64]Gap-16:A|2|
|Gap-16:B|2|
|BCFN(2+0,13-1U)|2|
|[Low1/64]BCFN(2+0,13-1U)|2|
|[Low1/64]mod3n(5):(0,9-0)|2|
|BCFN(2+0,13-0U)|1|
|[Low1/64]mod3n(5):(2,9-0)|1|
|[Low16/64]BCFN(2+4,13-1U)|1|
|[Low16/64]mod3n(5):(1,9-0)|1|
|[Low16/64]BCFN(2+1,13-1U)|1|
|[Low1/64]BCFN(2+1,13-2U)|1|
|[Low1/64]BCFN(2+2,13-2U)|1|
|[Low1/64]BCFN(2+0,13-2U)|1|
|mod3n(5):(0,9-0)|1|
|[Low4/64]BCFN(2+1,13-1U)|1|
|[Low4/64]BCFN(2+4,13-3U)|1|
|[Low1/64]BCFN(2+1,13-4U)|1|
|[Low4/64]BCFN(2+1,13-3U)|1|
|[Low4/64]mod3n(5):(1,9-0)|1|
|[Low4/64]mod3n(5):(2,9-2)|1|
|[Low1/64]BDayS2(4,24)[39]|1|
|[Low4/64]BCFN(2+10,13-6U)|1|
|[Low1/64]mod3n(5):(2,9-2)|1|
|[Low4/64]mod3n(5):(6,9-3)|1|
|[Low16/64]BCFN(2+5,13-4U)|1|
|[Low1/64]mod3n(5):(0,9-1)|1|
|[Low1/64]BCFN(2+1,13-3U)|1|
|[Low16/64]BRank(12):score:15360|1|
|BCFN(2+3,13-1U)|1|
|[Low1/64]BCFN(2+0,13-5U)|1|
|[Low1/64]BCFN(2+0,13-3U)|1|
|[Low4/64]BCFN(2+0,13-2U)|1|
|[Low4/64]BCFN(2+5,13-4U)|1|
|[Low1/64]BCFN(2+9,13-3U)|1|
|FPF/16:all|1|
|**Total**|**178**|

### Top/Bottom p-value distribuition of anomalies
This table displays the breakdown of p-values ​​close to 1 (top) and close to 0 (bottom); in an ideal uniform distribution the values ​​should be equal.  
| Top   |Bottom|**Total**|
|-------|------|---------|
|98|80|**178**|
