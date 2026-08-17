package lab1D;

public class NestedLoop {

	 public static void main(String[] args) {
	        multiplicationTable();
	    }

	    public static void multiplicationTable() {

	        for (int row = 1; row <= 10; row++) {

	            for (int col = 1; col <= 10; col++) {
	                System.out.printf("%5d", col * row);
	            }

	            System.out.println();
	        }
	    }
	}

