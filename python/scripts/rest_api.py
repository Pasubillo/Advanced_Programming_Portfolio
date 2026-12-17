from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field

app=FastAPI()
class Item(BaseModel):
    name:str=Field(min_length=1)
    quantity:int=Field(ge=0)

items={}
@app.put('/items/{item_id}')
def put(item_id:int,item:Item):
    items[item_id]=item
    return item

@app.get('/items/{item_id}')
def get(item_id:int):
    if item_id not in items: raise HTTPException(404,'Not found')
    return items[item_id]
