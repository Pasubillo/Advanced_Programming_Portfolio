import csv
from collections import defaultdict
from pathlib import Path
from tempfile import TemporaryDirectory

with TemporaryDirectory() as folder:
    totals=defaultdict(int)
    for region,amount in [('North',100),('South',200),('North',50)]: totals[region]+=amount
    path=Path(folder)/'report.csv'
    with path.open('w',newline='') as f:
        writer=csv.writer(f);writer.writerow(['region','total']);writer.writerows(sorted(totals.items()))
    print(path.read_text())
