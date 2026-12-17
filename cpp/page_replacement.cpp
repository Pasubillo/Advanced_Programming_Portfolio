#include <bits/stdc++.h>
using namespace std;
int main(){
list<int> pages;int faults=0;for(int x:{1,2,3,1,4,2}){auto i=find(pages.begin(),pages.end(),x);if(i==pages.end()){faults++;if(pages.size()==3)pages.pop_back();}else pages.erase(i);pages.push_front(x);}assert(faults==5);
cout << "PASS\n";
}
