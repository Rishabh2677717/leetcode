class Solution {
    static List<Integer> generateRow(int row){
        int ans =1;
        List<Integer> temp = new ArrayList<>();
        temp.add(ans);
        for(int col = 1;col<row;col++){
            ans = ans*(row-col);
            ans = ans/col;
            temp.add(ans);
        }
        return temp;
    }
    public List<List<Integer>> generate(int numRows) {
    List<List<Integer>> list = new ArrayList<>();
    
    for(int i=1;i<=numRows;i++){
       list.add(generateRow(i)); 
        
    }
    return list;
    }
}