#include <bits/stdc++.h>
using namespace std;
int main(){
vector<vector<int>>a={{1,2},{3,4}},b=a,c(2,vector<int>(2));vector<jthread> ts;for(int i=0;i<2;i++)ts.emplace_back([&,i]{for(int k=0;k<2;k++)for(int j=0;j<2;j++)c[i][j]+=a[i][k]*b[k][j];});ts.clear();assert(c[1][1]==22);
cout << "PASS\n";
}
