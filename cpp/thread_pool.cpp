#include <bits/stdc++.h>
using namespace std;
int main(){
mutex m; queue<int> q; for(int i=0;i<100;i++)q.push(i); atomic<int> sum=0; auto work=[&]{while(true){int x;{lock_guard l(m);if(q.empty())return;x=q.front();q.pop();}sum+=x;}}; jthread a(work),b(work);a.join();b.join();assert(sum==4950);
cout << "PASS\n";
}
