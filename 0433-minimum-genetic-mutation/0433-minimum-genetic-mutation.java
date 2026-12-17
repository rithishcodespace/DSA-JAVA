class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        // check whether endGene exists in bank
        boolean available = false;
        for(String gene : bank){
            if(gene.equals(endGene)){
                available = true;
                break;
            }
        }

        if(available == false)return -1;

        // bfs from startGene to endGene
        HashSet<String> set = new HashSet<>(); // to check whether a gene exists in bank
        for(String gene : bank){
            set.add(gene);
        }

        Queue<Element> q = new LinkedList<>();
        q.add(new Element(startGene, 0));

        while(!q.isEmpty()){
            Element e = q.poll();

            StringBuilder gene = new StringBuilder(e.str);

            if(gene.toString().equals(endGene)){
                return e.len;
            }

            for(int i=0;i<gene.length();i++){
                char org = gene.charAt(i);

                char[] choice = {'A','C','G','T'};
                
                for(char ch : choice){
                    gene.setCharAt(i, ch);
                    if(set.contains(gene.toString())){
                        q.add(new Element(new String(gene.toString()), e.len+1));
                        set.remove(gene.toString());
                    }
                }

                gene.setCharAt(i, org); // backtrack
            }
        }

        return -1;
    }
}
class Element{
    String str;
    int len;

    Element(String str, int len){
        this.str = str;
        this.len = len;
    }
}