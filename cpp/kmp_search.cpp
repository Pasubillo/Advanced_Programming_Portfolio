#include <bits/stdc++.h>
using namespace std;
int main(){
string p="abab",t="xxababab";vector<int> f(p.size());for(int i=1,j=0;i<(int)p.size();i++){while(j&&p[i]!=p[j])j=f[j-1];if(p[i]==p[j])j++;f[i]=j;}vector<int> hits;for(int i=0,j=0;i<(int)t.size();i++){while(j&&t[i]!=p[j])j=f[j-1];if(t[i]==p[j])j++;if(j==(int)p.size()){hits.push_back(i-j+1);j=f[j-1];}}assert(hits.size()==2);
cout << "PASS\n";
}
