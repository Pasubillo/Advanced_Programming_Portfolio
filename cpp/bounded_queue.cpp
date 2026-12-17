#include <bits/stdc++.h>
using namespace std;
int main(){
mutex m;condition_variable cv;queue<int>q;bool done=false;int sum=0;jthread consumer([&]{unique_lock l(m);while(true){cv.wait(l,[&]{return done||!q.empty();});while(!q.empty()){sum+=q.front();q.pop();}if(done)return;}});{lock_guard l(m);q.push(4);q.push(5);done=true;}cv.notify_one();consumer.join();assert(sum==9);
cout << "PASS\n";
}
