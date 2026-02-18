
public class Bit{
    /**
     * Instance variable
     */
    private int value;
    /**
     * Bit constructor
     * @param val - value of bit, can only be 1 or 0
     */
    public Bit(int val){
        if(val!=1&&val!=0){
            value = 0;
        }
        else{
            value = val;
        }
    }
     /**
      * Accessor for value instance variable
      * @return int value instance variable
      */
    public int getValue(){
        return value;
    }
    
    /**
     * Mutator for value instance variable
     * @param val - changes value instance variable to the value of this variable, can only be 1 or 0
     */
    public void setValue(int val){
        if(val==1||val==0){
            value = val;
        }
    }
    
    /**
     * Adds 2 bits together
     * @param b - bit that is being added to current bit
     * @return bit remainder/carry after addition
     */
    public Bit add(Bit b){
        int sum = value + b.getValue();
        Bit carry = new Bit(sum/2);
        value = sum%2;
        return carry;
    }
    
    /**
     * Adds 3 bits together
     * @param b - 1st bit that is being added to current bit
     * @param c - 2nd bit that is being added to current bit
     * @return bit remainder/carry after addition
     */
    public Bit add(Bit b, Bit c){
        int sum = value + b.getValue() + c.getValue();
        Bit carry = new Bit(sum/2);
        value = sum%2;
        return carry;
    }
    
    /**
     * Converts bit to string
     * @return String value of bit
     */
    public String toString(){
        return String.valueOf(value);
    }
}