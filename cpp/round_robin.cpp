#include <bits/stdc++.h>
using namespace std;
int main(){
queue<pair<int,int>>q;q.push({0,5});q.push({1,3});int time=0;vector<int>done(2);while(!q.empty()){auto [id,left]=q.front();q.pop();int run=min(2,left);time+=run;left-=run;if(left)q.push({id,left});else done[id]=time;}assert(done[0]==8&&done[1]==7);
cout << "PASS\n";
}
