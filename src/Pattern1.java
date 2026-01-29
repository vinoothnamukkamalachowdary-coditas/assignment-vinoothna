class Pattern1 {
  public static void main(String[] args) {
    for (int i = 1; i <= 4; i++) {
      for( int j = 1; j <= 4 - i; j++) {
        System.out.print(" ");
      }
      System.out.println("*".repeat(2*i-1));
    }
    for (int i = 3; i >= 1; i--) {
      for( int j = 3; j >= i ; j--) {
        System.out.print(" ");
      }
      System.out.println("*".repeat(2*i-1));
    }
  }
}
