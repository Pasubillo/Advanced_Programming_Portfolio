#include <bits/stdc++.h>
using namespace std;
int main(){
priority_queue<int>lo;priority_queue<int,vector<int>,greater<int>>hi;for(int x:{5,1,9,2}){lo.push(x);hi.push(lo.top());lo.pop();if(hi.size()>lo.size()){lo.push(hi.top());hi.pop();}}assert((lo.top()+hi.top())/2.0==3.5);
cout << "PASS\n";
}
