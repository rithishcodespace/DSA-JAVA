class Solution {
public:
    string replaceDigits(string s) 
    {  
      string ans;
      for(int i=0;i<s.length();i++)
      {
        if(isdigit(s[i]))
        {
            ans+=s[i-1]+s[i]-48;
        }
        else ans+=s[i];
      } 
      return ans;   
    }
};