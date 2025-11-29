package datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory;

public class ReadDataFromExcel {
	private Object workbookFactory;

	public static void main(String[] args) throws FileNotFoundException {
		//step1 :create FileInputStream object
		FileInputStream fis=new FileInputStream("./TestData/testscript.xlsx");
		
		
		//step2: create respective file type object
		