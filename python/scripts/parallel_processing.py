from concurrent.futures import ProcessPoolExecutor

def score(values):
    return sum(x*x for x in values)

if __name__=='__main__':
    chunks=[range(i,i+1000) for i in range(0,10000,1000)]
    with ProcessPoolExecutor(max_workers=4) as pool:
        assert sum(pool.map(score,chunks))==score(range(10000))
