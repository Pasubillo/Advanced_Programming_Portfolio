#include <bits/stdc++.h>
using namespace std;
int main(){
list<int> q; unordered_map<int,list<int>::iterator> m; auto touch=[&](int x){if(m.count(x))q.erase(m[x]);q.push_front(x);m[x]=q.begin();if(q.size()>2){m.erase(q.back());q.pop_back();}};touch(1);touch(2);touch(1);touch(3);assert(!m.count(2));
cout << "PASS\n";
}
