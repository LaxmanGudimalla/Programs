package ObjectAndDataHandling;

import java.lang.reflect.Field;

public class BookLoopMain {

	public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException {
		
		BookLoop book=new BookLoop();
		book.bookTitle="SHADE";
		book.author="Laxman";
		book.price=999.99;
		
//		System.out.println("title is : "+book.bookTitle+",auhtor : "+book.author+",price : "+book.price);

		//loop through all keys and values. 
		for(Field field: book.getClass().getDeclaredFields()) {				//book.getClass()-> returns class of object
			System.out.println(field.getName()+" : "+field.get(book));		//getDeclaredFields()-> return array of props
		}
		
	}

}
