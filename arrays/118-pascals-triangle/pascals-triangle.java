class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>(numRows);
        for(int i = 0 ; i < numRows ; i++)
        {
            List<Integer> row = new ArrayList<>(i+1);
            for(int j = 0 ; j <= i ; j++)
            {
                if(j == 0 || j == i){
                    row.add(1);
                }
                else{
                    List<Integer> prev = triangle.get(i - 1);
                    row.add(prev.get(j - 1) + prev.get(j));
                }
            }  
            triangle.add(row); 
        }
        return triangle ;
    }
}