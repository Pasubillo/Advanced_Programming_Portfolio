#include <bits/stdc++.h>
using namespace std;
int main(){
int state=0;for(char c:string("1011")){assert(c=='0'||c=='1');state=(state*2+c-'0')%3;}assert(state==2);
cout << "PASS\n";
}
