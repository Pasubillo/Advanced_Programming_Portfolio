# Advanced Programming Portfolio

![C++](https://img.shields.io/badge/C%2B%2B-20-00599C?logo=cplusplus&logoColor=white) ![Java](https://img.shields.io/badge/Java-21-ED8B00) ![Python](https://img.shields.io/badge/Python-3.11%2B-3776AB?logo=python&logoColor=white) ![Jupyter](https://img.shields.io/badge/Jupyter-Notebook-F37626?logo=jupyter&logoColor=white) ![Examples](https://img.shields.io/badge/Code%20Examples-75-2ea44f)

## Overview

A multi-language software engineering portfolio exploring algorithms, concurrent programming, backend architecture, artificial intelligence, machine learning, data analytics, and automation through focused technical demonstrations.

## Portfolio at a glance

| Language | Examples | Focus |
| --- | ---: | --- |
| C++ | 25 | Algorithms, data structures, concurrency and systems programming |
| Java | 25 | Design patterns, access control, fault tolerance and business logic |
| Python | 10 | Automation, data engineering and REST APIs |
| Jupyter Notebooks | 15 | Machine learning, statistical analysis and forecasting |
| **Total** | **75** | |

## Repository structure

```text
advanced-programming-portfolio/
├── cpp/
├── java/
├── python/
│   ├── notebooks/
│   └── scripts/
├── requirements.txt
├── .gitignore
└── README.md
```

## Getting started

Download or clone this repository and open its root directory in your terminal.

### C++ — GCC with C++20 support

Use GCC on Windows (MinGW-w64), WSL, or Linux. The examples use GCC-specific headers.

```bash
g++ -std=c++20 -pthread cpp/lru_cache.cpp -o demo.exe
```

Run on Windows PowerShell: `./demo.exe`. On Linux or WSL: `./demo.exe`.

### Java — JDK 21

```bash
javac java/LruCache.java
java -cp java LruCache
```

### Python — Python 3.11 or newer

Create a virtual environment:

```powershell
python -m venv .venv
.\.venv\Scripts\Activate.ps1
python -m pip install -r requirements.txt
```

On Linux or macOS, activate with `source .venv/bin/activate` instead.

Launch the notebooks:

```bash
jupyter lab
```

Open `python/notebooks/` and run the cells in order.

Start the local REST API demonstration:

```bash
python -m uvicorn rest_api:app --app-dir python/scripts
```

Open [interactive API documentation](http://127.0.0.1:8000/docs) while the server is running. Replace `rest_api` with `ml_api` to explore the machine learning API.

## Project index


### cpp

- [bloom_filter](cpp/bloom_filter.cpp)
- [bounded_queue](cpp/bounded_queue.cpp)
- [dfa](cpp/dfa.cpp)
- [dijkstra](cpp/dijkstra.cpp)
- [edit_distance](cpp/edit_distance.cpp)
- [event_bus](cpp/event_bus.cpp)
- [fenwick_tree](cpp/fenwick_tree.cpp)
- [huffman_cost](cpp/huffman_cost.cpp)
- [interval_scheduler](cpp/interval_scheduler.cpp)
- [kmp_search](cpp/kmp_search.cpp)
- [knapsack](cpp/knapsack.cpp)
- [lexer](cpp/lexer.cpp)
- [lru_cache](cpp/lru_cache.cpp)
- [matrix_multiply](cpp/matrix_multiply.cpp)
- [order_matching](cpp/order_matching.cpp)
- [page_replacement](cpp/page_replacement.cpp)
- [rolling_median](cpp/rolling_median.cpp)
- [round_robin](cpp/round_robin.cpp)
- [run_length_codec](cpp/run_length_codec.cpp)
- [segment_tree](cpp/segment_tree.cpp)
- [thread_pool](cpp/thread_pool.cpp)
- [token_bucket](cpp/token_bucket.cpp)
- [topological_sort](cpp/topological_sort.cpp)
- [trie](cpp/trie.cpp)
- [union_find](cpp/union_find.cpp)

### java

- [AccessControl](java/AccessControl.java)
- [AsyncPipeline](java/AsyncPipeline.java)
- [AuditChain](java/AuditChain.java)
- [BankTransfer](java/BankTransfer.java)
- [BinaryCodec](java/BinaryCodec.java)
- [CircuitBreaker](java/CircuitBreaker.java)
- [Deduplication](java/Deduplication.java)
- [DependencyInjection](java/DependencyInjection.java)
- [EventBus](java/EventBus.java)
- [FileIntegrity](java/FileIntegrity.java)
- [FraudRules](java/FraudRules.java)
- [HttpParser](java/HttpParser.java)
- [InventoryLedger](java/InventoryLedger.java)
- [LruCache](java/LruCache.java)
- [MovingForecast](java/MovingForecast.java)
- [ParallelReduction](java/ParallelReduction.java)
- [ParkingAllocator](java/ParkingAllocator.java)
- [PasswordHash](java/PasswordHash.java)
- [PriorityDispatch](java/PriorityDispatch.java)
- [RateLimiter](java/RateLimiter.java)
- [ResourcePool](java/ResourcePool.java)
- [RetryPolicy](java/RetryPolicy.java)
- [SlidingWindow](java/SlidingWindow.java)
- [TaskScheduler](java/TaskScheduler.java)
- [WorkflowEngine](java/WorkflowEngine.java)

### python/notebooks

- [ab_testing](python/notebooks/ab_testing.ipynb)
- [anomaly_detection](python/notebooks/anomaly_detection.ipynb)
- [customer_churn](python/notebooks/customer_churn.ipynb)
- [customer_segmentation](python/notebooks/customer_segmentation.ipynb)
- [demand_forecast](python/notebooks/demand_forecast.ipynb)
- [exploratory_analysis](python/notebooks/exploratory_analysis.ipynb)
- [fraud_detection](python/notebooks/fraud_detection.ipynb)
- [image_classification](python/notebooks/image_classification.ipynb)
- [monte_carlo_risk](python/notebooks/monte_carlo_risk.ipynb)
- [neural_network](python/notebooks/neural_network.ipynb)
- [pca](python/notebooks/pca.ipynb)
- [predictive_maintenance](python/notebooks/predictive_maintenance.ipynb)
- [recommendation](python/notebooks/recommendation.ipynb)
- [sales_forecasting](python/notebooks/sales_forecasting.ipynb)
- [sentiment_analysis](python/notebooks/sentiment_analysis.ipynb)

### python/scripts

- [async_tasks](python/scripts/async_tasks.py)
- [backup_manager](python/scripts/backup_manager.py)
- [etl_pipeline](python/scripts/etl_pipeline.py)
- [file_integrity](python/scripts/file_integrity.py)
- [ml_api](python/scripts/ml_api.py)
- [parallel_processing](python/scripts/parallel_processing.py)
- [report_generator](python/scripts/report_generator.py)
- [rest_api](python/scripts/rest_api.py)
- [risk_analysis](python/scripts/risk_analysis.py)
- [semantic_search](python/scripts/semantic_search.py)

## Scope and limitations

These examples are educational prototypes and focused technical demonstrations, not production-ready applications or completed client engagements. Some use synthetic data and simplified business rules. Full end-to-end testing, security hardening, and production deployment have not been verified.

## Future development

- Expand selected demonstrations into complete applications.
- Add automated tests, benchmarks, and continuous integration.
- Document architecture decisions and reproducible model evaluation.

## Contact and collaboration

For project inquiries or collaboration, use the contact information on my GitHub profile.
