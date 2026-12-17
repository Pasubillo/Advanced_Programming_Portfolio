#include <bits/stdc++.h>
using namespace std;
int main(){
vector<pair<int,int>>a={{1,3},{2,5},{3,4},{4,7}};sort(a.begin(),a.end(),[](auto x,auto y){return x.second<y.second;});int end=INT_MIN,count=0;for(auto [s,e]:a)if(s>=end){end=e;count++;}assert(count==3);
cout << "PASS\n";
}
