#include <bits/stdc++.h>
using namespace std;
int main(){
vector<int>t(8);for(int i=0;i<4;i++)t[4+i]=i+1;for(int i=3;i;i--)t[i]=t[2*i]+t[2*i+1];int s=0;for(int l=5,r=8;l<r;l/=2,r/=2){if(l%2)s+=t[l++];if(r%2)s+=t[--r];}assert(s==9);
cout << "PASS\n";
}
