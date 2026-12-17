#include <bits/stdc++.h>
using namespace std;
int main(){
double tokens=5,rate=2;auto allow=[&](double elapsed){tokens=min(5.0,tokens+elapsed*rate);if(tokens<1)return false;tokens--;return true;};for(int i=0;i<5;i++)assert(allow(0));assert(!allow(0));assert(allow(.5));
cout << "PASS\n";
}
