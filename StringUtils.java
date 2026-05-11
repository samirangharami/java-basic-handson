class StringUtils{
  public static boolean containsChar(String word, char letter){
    for(int index = 0; index < word.length(); index++){
      if(word.charAt(index) == letter) return true;
    }

    return false;
  }

  public static String reverse(String word){
    String reversed = "";
    for(int index = word.length() - 1; index >= 0; index--){
      reversed += word.charAt(index);
    }

    return reversed;
  }

  public static String replaceAll(String word, char toBeReplaced, char replacer){
    String replaced = "";

    for(int index = 0; index < word.length(); index++){
      replaced += word.charAt(index) == toBeReplaced 
      ? replacer 
      : word.charAt(index);
    }

    return replaced;
  }
}