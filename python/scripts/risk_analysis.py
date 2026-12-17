from math import radians,sin,cos,asin,sqrt

def distance(a,b):
    lat1,lon1=map(radians,a);lat2,lon2=map(radians,b)
    h=sin((lat2-lat1)/2)**2+cos(lat1)*cos(lat2)*sin((lon2-lon1)/2)**2
    return 6371*2*asin(sqrt(min(1,h)))

# Fictional coordinates for a proximity-only demonstration.
centers={'A':(10.1,120.1),'B':(10.5,120.5)}
print(min(centers,key=lambda k:distance((10,120),centers[k])))
