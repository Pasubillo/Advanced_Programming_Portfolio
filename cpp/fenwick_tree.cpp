#include <bits/stdc++.h>
using namespace std;
int main(){
vector<int>b(9);auto add=[&](int i,int x){for(;i<9;i+=i&-i)b[i]+=x;};auto sum=[&](int i){int s=0;for(;i;i-=i&-i)s+=b[i];return s;};add(2,5);add(4,7);assert(sum(4)-sum(2)==7);
cout << "PASS\n";
}
