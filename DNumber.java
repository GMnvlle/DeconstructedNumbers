import java.util.ArrayList;
public class DNumber{
    /**
     * Instance variable
     */
    private ArrayList<Bit> bits;
    private static final int SIZE = 8;
     /**
      * Decimal number, gets stored in ArrayList as bit value
      * Is automatically set to 0
      */
    public DNumber(){
        bits = new ArrayList<>();
        for(int i=0;i<SIZE;i++){
            bits.add(new Bit(0));
        }
    }
    /**
      * Decimal number, gets stored in ArrayList as bit value
      * @param n - decimal number getting converted to binary
      */
    public DNumber(int n){
        bits = new ArrayList<>();
        for(int i=0;i<SIZE;i++){
            bits.add(new Bit(0));
        }
        for(int i=SIZE-1;i>=0;i--){
            bits.set(i,new Bit(n%2));
            n/=2;
        }
    }
    
    /**
     * Converts bits ArrayList to string
     * @return String value of bits ArrayList
     */
    public String toString(){
        String strBit = "";
        for(Bit currBit:bits){
            strBit+=currBit;
        }
        return strBit;
    }
    
    /**
     * Accessor for bits instance variable
     * @return ArrayList<> bits instance variable
     */
    public ArrayList<Bit> getBits(){
        return bits;
    }
    
    /**
     * Adds bit ArrayLists together
     * @param d - DNumber getting added to current DNumber
     */
    public void add(DNumber d){
        Bit carry = new Bit(0);
        for(int i=SIZE-1;i>=0;i--){
             carry = bits.get(i).add(carry, d.getBits().get(i));
        }
        if(carry.getValue() == 1){
            System.out.println("Error: Overflow");
        }
    }
    
    /**
     * Converts ArrayList bits to decimal
     * @return int decimal value
     */
    public int toDecimal(){
        int num = 0;
        int currNum = 1;
        for(int i=SIZE-1;i>=0;i--){
            if (bits.get(i).getValue()==1) {
                num+=currNum;
            }
            currNum*=2;
        }
        return num;
    }
    
    /**
     * Converts ArrayList bits to hexadecimal
     * @return String hexadecimal value
     */
    public String toHex() {
        String hex = "";
        String hexDigits = "0123456789ABCDEF";
        
        for(int i=0;i<2;i++){
            int value = 0;
            for(int j=0;j<4;j++){
                int bitIndex=i*4+j;
                value=value*2+bits.get(bitIndex).getValue();
            }
            hex += hexDigits.charAt(value);
        }
        
        return hex;
    }
}