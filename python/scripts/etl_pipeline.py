import sqlite3
import pandas as pd

def transform(df):
    return df.drop_duplicates('id').assign(total=lambda d:d.qty*d.price)

with sqlite3.connect(':memory:') as db:
    data=transform(pd.DataFrame({'id':[1,2,2],'qty':[3,2,2],'price':[10,20,20]}))
    data.to_sql('sales',db,index=False)
    assert db.execute('select sum(total) from sales').fetchone()[0]==70
