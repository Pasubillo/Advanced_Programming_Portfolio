#include <bits/stdc++.h>
using namespace std;
int main(){
string s="sum + 123";regex re("[A-Za-z_][A-Za-z_0-9]*|[0-9]+|[+]");vector<string>v;for(sregex_iterator i(s.begin(),s.end(),re),e;i!=e;++i)v.push_back(i->str());assert(v.size()==3&&v[2]=="123");
cout << "PASS\n";
}
