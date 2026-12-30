class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) 
    {
      int count=0;  
      vector<string> keys;
      for(int i=0;i<arr.size();i++)
      {
        for(int j=0;j<arr.size();j++)
        {
            if(arr[i] == arr[j])count++;
        }
        if(count==1)
        {
            keys.push_back(arr[i]);
        }
        count=0;
      }
      if(keys.size()>=1 && k<=keys.size())return keys[k-1]; 
      else return "";  
    }
};