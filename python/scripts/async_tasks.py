import asyncio

async def process(item,limit):
    async with limit:
        await asyncio.sleep(.01)
        return item**2

async def main():
    limit=asyncio.Semaphore(4)
    results=await asyncio.gather(*(process(i,limit) for i in range(20)))
    assert sum(results)==2470

if __name__=='__main__': asyncio.run(main())
