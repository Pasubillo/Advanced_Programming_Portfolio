#include <bits/stdc++.h>
using namespace std;
int main(){
vector<vector<int>>g={{1,2},{3},{3},{}};vector<int>d(4);for(auto &a:g)for(int v:a)d[v]++;queue<int>q;for(int i=0;i<4;i++)if(!d[i])q.push(i);vector<int>o;while(!q.empty()){int u=q.front();q.pop();o.push_back(u);for(int v:g[u])if(!--d[v])q.push(v);}assert(o.size()==4&&o.back()==3);
cout << "PASS\n";
}
