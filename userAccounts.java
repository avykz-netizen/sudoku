class userAccounts {
   String username;
   SudokuSet set;
   public userAccounts(String username) {
       this.username = username;
       this.set = new SudokuSet();
   }
   public String getUsername() {
       return username;
   }
   public SudokuSet getSudokuSet() {
       return set;
   }
}
