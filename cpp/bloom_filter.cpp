#include <bits/stdc++.h>
using namespace std;
int main(){
bitset<1024>b;auto h=[](string s,int salt){return hash<string>{}(s+to_string(salt))%1024;};for(int i=0;i<4;i++)b.set(h("client",i));bool found=true;for(int i=0;i<4;i++)found&=b.test(h("client",i));assert(found);
cout << "PASS\n";
}
