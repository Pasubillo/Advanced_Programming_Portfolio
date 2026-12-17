#include <bits/stdc++.h>
using namespace std;
int main(){
vector<int> p(10),s(10,1);iota(p.begin(),p.end(),0);function<int(int)> f=[&](int x){return p[x]==x?x:p[x]=f(p[x]);};auto join=[&](int a,int b){a=f(a);b=f(b);if(a==b)return;if(s[a]<s[b])swap(a,b);p[b]=a;s[a]+=s[b];};join(1,2);join(2,3);assert(f(1)==f(3));
cout << "PASS\n";
}
