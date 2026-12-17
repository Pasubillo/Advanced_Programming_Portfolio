#include <bits/stdc++.h>
using namespace std;
int main(){
priority_queue<int>bids;priority_queue<int,vector<int>,greater<int>>asks;for(int x:{100,105})bids.push(x);for(int x:{103,110})asks.push(x);int trades=0;while(!bids.empty()&&!asks.empty()&&bids.top()>=asks.top()){bids.pop();asks.pop();trades++;}assert(trades==1);
cout << "PASS\n";
}
