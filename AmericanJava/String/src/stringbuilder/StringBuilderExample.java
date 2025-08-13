package stringbuilder;

public class StringBuilderExample {

	public static void main(String[] args) {
		
		
		StringBuffer builder = new StringBuffer("Welcome to");
		builder.append(" Java"); //mutable buffer object
		//buffer.append(" David"); //mutable buffer object
		//builder.append(" this si a test"); //mutable buffer object
		
		System.out.println(builder);
		System.out.println(builder.length());
		System.out.println(builder.insert(builder.length(), " World"));
		System.out.println(builder.reverse());
		System.out.println(builder.reverse());
		System.out.println(builder.delete(0, 11));
		
		
		
		
		
		
		
		
		

	}

}
