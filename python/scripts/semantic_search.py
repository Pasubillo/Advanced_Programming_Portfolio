from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity

docs=['database backup recovery','machine learning classification','database indexing query']
v=TfidfVectorizer(); matrix=v.fit_transform(docs)
scores=cosine_similarity(v.transform(['database recovery']),matrix)[0]
print(sorted(zip(scores,docs),reverse=True))
