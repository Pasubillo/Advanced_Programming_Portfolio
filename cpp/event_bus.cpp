#include <bits/stdc++.h>
using namespace std;
int main(){
vector<function<void(int)>> handlers;int total=0;handlers.push_back([&](int x){total+=x;});handlers.push_back([&](int x){total+=2*x;});for(auto &h:handlers)h(3);assert(total==9);
cout << "PASS\n";
}
