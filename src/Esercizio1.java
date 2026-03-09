import java.util.Arrays;

public class Esercizio1 {
  public static void main (String[] args){
    System.out.println(moltiplica(3,4));
    System.out.println(concatena("Pippo ", "Baudo"));
    System.out.println(Arrays.toString(inserisciInArray(new String[]{"Mi", "piace", "mangiare", "le", "banane"}, "sempre")));
  }

  static int moltiplica(int num1, int num2){
    return num1*num2;
  }

  static String concatena(String words1, String words2){
    return words1+words2;
  }

  static String[] inserisciInArray(String[] arrayDaModificare, String elementoDaAggiungere){
      return new String[]{arrayDaModificare[0], arrayDaModificare[1], elementoDaAggiungere, arrayDaModificare[2], arrayDaModificare[3], arrayDaModificare[4]};
  }
}