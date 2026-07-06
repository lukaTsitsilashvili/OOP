// Transaction.java
/*
 (provided code)
 Transaction is just a dumb struct to hold
 one transaction. Supports toString.
*/
public class Transaction {
	private final int from;
	private final int to;
	private final int amount;
	
   	public Transaction(int from, int to, int amount) {
		this.from = from;
		this.to = to;
		this.amount = amount;
	}

    public int from(){
           return from;
    }

    public int to(){
           return to;
    }

    public int amount(){
           return amount;
    }


	public String toString() {
		return("from:" + from + " to:" + to + " amt:" + amount);
	}
}
