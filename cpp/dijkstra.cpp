#include <bits/stdc++.h>
using namespace std;
int main(){
vector<vector<pair<int,int>>> g={{{1,4},{2,1}},{{}},{{1,2}}};g[1].clear();vector<int>d(3,INT_MAX);d[0]=0;priority_queue<pair<int,int>,vector<pair<int,int>>,greater<>>q;q.push({0,0});while(!q.empty()){auto [w,u]=q.top();q.pop();if(w!=d[u])continue;for(auto [v,c]:g[u])if(w+c<d[v]){d[v]=w+c;q.push({d[v],v});}}assert(d[1]==3);
cout << "PASS\n";
}
