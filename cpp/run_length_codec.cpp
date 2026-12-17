#include <bits/stdc++.h>
using namespace std;
int main(){
string s="aaabbc";vector<pair<char,int>>r;for(char c:s){if(!r.empty()&&r.back().first==c)r.back().second++;else r.push_back({c,1});}string out;for(auto [c,k]:r)out.append(k,c);assert(out==s);
cout << "PASS\n";
}
