package tests;

import static org.junit.Assert.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import implementation.BinarySearchTree;
import implementation.GetDataIntoArrays;
import implementation.TreeIsEmptyException;
import implementation.TreeIsFullException;
import junit.framework.Assert;

/* The following directive executes tests in sorted order */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)

public class StudentTests {
	
	/* Remove the following test and add your tests */
	
	@Test
	public void test1() throws TreeIsEmptyException, IOException {
		String answer = "******Test #1******\n";
		BinarySearchTree<String, Integer> bst = new BinarySearchTree<String, Integer>(String.CASE_INSENSITIVE_ORDER, 20);
		
		try {
			bst.add("D", 4);
			bst.add("B", 2);
			bst.add("C", 3);
			bst.add("A", 1);
			bst.add("F", 6);
			bst.add("E", 5);
			bst.add("G", 7);
			
			answer += bst.toString() + "\n";
			answer += "Min: " + bst.getMinimumKeyValue().getKey() + " " + bst.getMinimumKeyValue().getValue() + "\n";
			answer += "Max: " + bst.getMaximumKeyValue().getKey() + " " + bst.getMaximumKeyValue().getValue() + "\n";
			
			System.out.println(answer);
			
			String fileContent = new String(Files.readAllBytes(Paths.get("test1.txt")), StandardCharsets.UTF_8);
			assertEquals(fileContent.trim(), answer.trim());
			
		} catch (TreeIsFullException e){
			System.err.println(e.getMessage());
		} 		
	}
	
	
	@Test
	public void test2() throws TreeIsEmptyException, IOException {
		String answer = "******Test #2******\n";

		BinarySearchTree<String, Integer> bst = new BinarySearchTree<String, Integer>(String.CASE_INSENSITIVE_ORDER, 20);
		
		try {
			bst.add("D", 4);
			bst.add("B", 2);
			bst.add("C", 3);
			bst.add("A", 1);
			bst.add("F", 6);
			bst.add("E", 5);
			bst.add("G", 7);
			
			answer += bst.toString() + "\n";
			answer += "Finding D: " + bst.find("D").getKey() + " " + bst.find("D").getValue() + "\n";
			bst.delete("B");
			answer += "Deleted B: " + bst.toString() + "\n";
			System.out.println(answer);
			
			String fileContent = new String(Files.readAllBytes(Paths.get("test2.txt")), StandardCharsets.UTF_8);
			assertEquals(fileContent.trim(), answer.trim());

		} catch (TreeIsFullException e){
			System.err.println(e.getMessage());
		} 		
	}
	
	@Test
	public void test3() throws TreeIsEmptyException, IOException {
		String answer = "******Test #3******\n";
		
		BinarySearchTree<String, Integer> bst = new BinarySearchTree<String, Integer>(String.CASE_INSENSITIVE_ORDER, 20);
		
		try {
			bst.add("D", 4);
			bst.add("B", 2);
			bst.add("C", 3);
			bst.add("A", 1);
			bst.add("F", 6);
			bst.add("E", 5);
			bst.add("G", 7);

			GetDataIntoArrays<String, Integer> callback = new GetDataIntoArrays<String, Integer>();
			bst.processInorder(callback);
			
			answer += "Keys: " + callback.getKeys() + "\n";
			answer += "Values: " + callback.getValues() + "\n";
			
			System.out.println(answer);
			
			String fileContent = new String(Files.readAllBytes(Paths.get("test3.txt")), StandardCharsets.UTF_8);
			assertEquals(fileContent.trim(), answer.trim());
			
		} catch (TreeIsFullException e){
			System.err.println(e.getMessage());
		} 		
	}
	

	@Test
	public void test4() throws TreeIsEmptyException, IOException {
		String answer = "******Test #4******\n";
		
		BinarySearchTree<String, Integer> bst = new BinarySearchTree<String, Integer>(String.CASE_INSENSITIVE_ORDER, 20);
		
		try {
			bst.add("D", 4);
			bst.add("B", 2);
			bst.add("C", 3);
			bst.add("A", 1);
			bst.add("F", 6);
			bst.add("E", 5);
			bst.add("G", 7);
			
			BinarySearchTree<String, Integer> subBst = bst.subTree("C", "G");
			answer += "SubTree: " + subBst + "\n";
			System.out.println(answer);
			
			String fileContent = new String(Files.readAllBytes(Paths.get("test4.txt")), StandardCharsets.UTF_8);
			assertEquals(fileContent.trim(), answer.trim());
			
		} catch (TreeIsFullException e){
			System.err.println(e.getMessage());
		} 		
	}
}
