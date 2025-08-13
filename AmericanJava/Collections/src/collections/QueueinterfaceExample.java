package collections;

import java.util.LinkedList;
import java.util.Queue;

public class QueueinterfaceExample {

	public static void main(String[] args) {

		Queue<String> carsQueue = new LinkedList<String>();
		
		carsQueue.add("Mercedes");
		carsQueue.offer("Ferrari");
		carsQueue.offer("Ford");
		carsQueue.offer("BMW");
		carsQueue.offer("Opel");
		
		System.out.println("carsQueue = "+ carsQueue);
		System.out.println("Size = "+ carsQueue.size());
		System.out.println("First element = "+ carsQueue.element());//exception
		System.out.println("First element = "+ carsQueue.peek());//not exception
		//System.out.println("Removed element = "+ carsQueue.poll());//not exception poll removes an element
		System.out.println("carsQueue = "+ carsQueue);
		System.out.println("Size = "+ carsQueue.size());
		//System.out.println("Removed element = "+ carsQueue.remove());
		System.out.println("CarsQueue = "+ carsQueue );
		System.out.println("Size = "+ carsQueue.size());
		/*
		//System.out.println("Removed element = "+ carsQueue.remove());
		System.out.println("CarsQueue = "+ carsQueue );
		System.out.println("Size = "+ carsQueue.size());
		
		//System.out.println("Removed element = "+ carsQueue.remove());
		System.out.println("CarsQueue = "+ carsQueue );
		System.out.println("Size = "+ carsQueue.size());
		
		//System.out.println("Removed element = "+ carsQueue.remove());// remove throws an exception
		System.out.println("CarsQueue = "+ carsQueue );
		System.out.println("Size = "+ carsQueue.size());
		
		//System.out.println("Removed element = "+ carsQueue.poll()); //poll doesnt throw exception
		System.out.println("CarsQueue = "+ carsQueue );
		System.out.println("Size = "+ carsQueue.size());
		
		//System.out.println("Removed element = "+ carsQueue.poll());
		System.out.println("CarsQueue = "+ carsQueue );
		System.out.println("Size = "+ carsQueue.size());
		*/
		
		//FIFO
		
		int size = carsQueue.size();
		for (int i = 0; i < size; i++) {
			 
			System.out.println("Removed element = " + carsQueue.poll());
			
		}
		
		System.out.println("carsQueue = " + carsQueue);
		
//		System.out.println("First element = "+ carsQueue.peek());//not exception

//		System.out.println("First element = "+ carsQueue.element());//exception
		
//		System.out.println("Removed element = "+ carsQueue.poll());

//		System.out.println("Removed element = "+ carsQueue.remove());// remove throws an exception

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
