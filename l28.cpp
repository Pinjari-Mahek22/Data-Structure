#include<iostream>
#include<string>
using namespace std;
 class solution
{
    public:
    int strma(string hay,string need)
    {
        for(int i=0;i<=hay.length();i++)
        {
            int j;
            for(j=0;j<need.length();j++)
            {
                if(hay[i+j]!=need[j])
                {
                    break;
                }
                
            }
            if(j==need.length())
            {
                return i;
            }
        }
            return -1;
    }
};
int main()
{
    solution obj;
    string h="hello";
    string n="ll";
    cout<<obj.strma(h,n);
}
