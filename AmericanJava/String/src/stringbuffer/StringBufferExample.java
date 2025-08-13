package stringbuffer;

public class StringBufferExample {

	public static void main(String[] args) {
		
		StringBuffer buffer = new StringBuffer("Welcome to");
		buffer.append(" Java"); //mutable buffer object
		//buffer.append(" David"); //mutable buffer object
		buffer.append(" this si a test"); //mutable buffer object
		
		System.out.println(buffer);
		System.out.println(buffer.length());
		System.out.println(buffer.insert(buffer.length(), " World"));
		System.out.println(buffer.reverse());
		System.out.println(buffer.reverse());
		System.out.println(buffer.delete(0, 11));
		System.out.println(buffer.delete(0, 11));// it no longer prints 
		System.out.println(buffer + " hi");
		System.out.println(buffer.insert(buffer.length(), " World"));
		System.out.println(buffer.delete(0, 11));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
