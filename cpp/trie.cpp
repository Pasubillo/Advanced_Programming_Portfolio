#include <bits/stdc++.h>
using namespace std;
int main(){
struct Node{map<char,unique_ptr<Node>> next;bool end=false;};Node root;auto p=&root;for(char c:string("cloud")){auto &v=p->next[c];if(!v)v=make_unique<Node>();p=v.get();}p->end=true;p=&root;for(char c:string("cloud"))p=p->next.at(c).get();assert(p->end);
cout << "PASS\n";
}
