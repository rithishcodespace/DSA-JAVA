// 1. Greedily pack as many words as possible in each line.
// 2. Each line must contain exactly maxWidth characters.
// 3. Distribute extra spaces evenly between words.
// 4. If spaces cannot be divided equally, give extra spaces to leftmost gaps.
// 5. If a line contains only one word, append all remaining spaces at the end.
// 6. The last line must be left-justified:
//    - Add exactly one space between words.
//    - Append remaining spaces at the end.
// 7. Return all formatted lines.

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();

        // send correct no.of strings
        int len=0, count=0;
        List<String> temp = new ArrayList<>();

        for(int i=0;i<words.length;i++){
            len += words[i].length();
            temp.add(words[i]);

            if((len + temp.size()-1) == maxWidth){
                createString(result, temp, maxWidth, len, false);
                temp.clear();
                len=0;
            }

            if((len + temp.size()-1) > maxWidth){
                len -= words[i].length();
                temp.remove(temp.size()-1);

                createString(result, temp, maxWidth, len, false);

                temp.clear();
                i--;
                len=0;
            }
        }

        // left out ones
        if(temp.size() > 0){
            createString(result, temp, maxWidth, len, true);
            temp.clear();
            len=0;
        }

        return result;

    }
    public void createString(List<String> result, List<String> temp, int target, int len, boolean lastLine){
        StringBuilder sb = new StringBuilder();

        // left justified: last line or single word
        if(lastLine || temp.size() == 1){
            for(int i=0;i<temp.size();i++){
                sb.append(temp.get(i));
                if(i != temp.size()-1){
                    sb.append(' ');
                }
            }
        }
        else{
            int gaps = temp.size()-1;
            int space = (target-len)/gaps;
            int extraSpace = (target-len)%gaps;

            for(int i=0;i<temp.size();i++){
                sb.append(temp.get(i));

                if(i != temp.size()-1){
                    int count = space;

                    if(extraSpace > 0){
                        count++;
                        extraSpace--;
                    }

                    for(int j=0;j<count;j++){
                        sb.append(' ');
                    }
                }
            }
        }

        // add trailing space
        while(sb.length() < target){
            sb.append(' ');
        }

        result.add(sb.toString());
    }
}