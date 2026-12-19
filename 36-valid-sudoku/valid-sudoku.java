   class Solution {
    
    public boolean isValidSudoku(char[][] board) {
        HashSet <String>set=new HashSet<>();
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    String row=board[i][j]+"foundAtRow"+i;
                    String col=board[i][j]+"foundAtCol"+j;
                    String grid=board[i][j]+"foundAtRow"+(i-i%3)+"ColAt"+(j-j%3);
                    if(set.add(row)==false|| set.add(col)==false||set.add(grid)==false){
                        return false;
                    }
                }
            }
        }
        return true;
    }

}
    