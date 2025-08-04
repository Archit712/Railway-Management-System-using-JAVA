package Admin;
// Java program to print all files
// in a folder(and sub-folders)

import java.io.File;
import java.nio.file.Paths;

class AdminTickets{
    static String dir_path = Paths.get(".").toAbsolutePath().normalize().toString();
	static void RecursivePrint(File[] arr, int index, int level,String[] files)
	{
		// terminate condition
		if (index == arr.length)
			return;
		

		// tabs for internal levels
		for (int i = 0; i < level; i++)
			System.out.print("\t");

		// for files
		if (arr[index].isFile())
			files[index] = arr[index].getName().toString().replace(".txt","");
		index+=1;
		RecursivePrint(arr,index, level,files);
	}

	// Driver Method
	static public String[] printFiles()
	{
		// Provide full path for directory(change
		// accordingly)
		String maindirpath
			= dir_path+"/tickets/";
		String[] files = new String[100];
		// File object
		File maindir = new File(maindirpath);
		int index = 0;
		if (maindir.exists() && maindir.isDirectory()) {
			
			// array for files and sub-directories
			// of directory pointed by maindir
			File arr[] = maindir.listFiles();

			// Calling recursive method
			RecursivePrint(arr, index, 0,files);
		}
		int i =1;
		for(String file:files){
			if(file!=null){
				System.out.println(Integer.toString(i)+" - "+file);
				i++;
			}
		}
		return files;
	}
}
