#include <bits/stdc++.h>
using namespace std;
int main(){
priority_queue<int,vector<int>,greater<int>>q;for(int x:{5,9,12,13,16,45})q.push(x);int cost=0;while(q.size()>1){int a=q.top();q.pop();int b=q.top();q.pop();cost+=a+b;q.push(a+b);}assert(cost==224);
cout << "PASS\n";
}
