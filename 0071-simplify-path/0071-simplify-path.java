class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] directory = path.split("/");

        for(int i=0;i<directory.length;i++){
            if(directory[i].equals("..")){
                if(!stack.isEmpty())stack.pop();
            }
            else if(!directory[i].equals(".") && !directory[i].equals("")){
                stack.push(directory[i]);
            }
        }

        StringBuilder sb = new StringBuilder();
        for(String x : stack){
            sb.append("/");
            sb.append(x);
        }

        return sb.length() == 0 ? "/" : sb.toString();
    }
}