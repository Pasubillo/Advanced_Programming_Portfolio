#include <bits/stdc++.h>
using namespace std;
int main(){
vector<int>d(6);for(auto [w,v]:vector<pair<int,int>>{{2,3},{3,5},{4,6}})for(int j=5;j>=w;j--)d[j]=max(d[j],d[j-w]+v);assert(d[5]==8);
cout << "PASS\n";
}
