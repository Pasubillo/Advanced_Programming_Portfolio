from fastapi import FastAPI
from pydantic import BaseModel, Field
from sklearn.datasets import load_iris
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler
from sklearn.linear_model import LogisticRegression

X,y=load_iris(return_X_y=True)
model=make_pipeline(StandardScaler(),LogisticRegression()).fit(X,y)
app=FastAPI()
class Features(BaseModel):
    values:list[float]=Field(min_length=4,max_length=4)

@app.post('/predict')
def predict(data:Features):
    return {'class':int(model.predict([data.values])[0]),'probabilities':model.predict_proba([data.values])[0].tolist()}
