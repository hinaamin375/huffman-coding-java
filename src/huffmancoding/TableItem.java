/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package huffmancoding;

public class TableItem {
   /**
   * the letter
   */
   char key;
   /**
   * the frequency of the letter
   */
   int freq;
   /**
   * the encoded binary representation
   */
   String Enc;
   /**
   * constructor for the object
   * @param theKey character input
   * @param thefreq frequency input
   * @param theEnc encodeing input
   */
   public TableItem(char theKey, int thefreq, String theEnc){
       key = theKey;
       freq = thefreq;
       Enc = theEnc;
   }
   /**
   * method to return the key
   * @return character in the object
   */
   public char getKey() {
       return key;
   }
   /**
   * method to return the encoded string
   * @return binary encode in the object
   */
   public String getEnc(){
       return Enc;
   }
   /**
   * method to return the freq int
   * @return frequency of the character appeared
   */
   public int getfreq() {
       return freq;
   }
   public String toString() {
       return ("Char: " + key + " Freq: " + freq + " Enc: " + Enc + "\n");
   }
}