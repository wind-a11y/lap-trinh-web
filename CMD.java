package lab_2;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.StringTokenizer;

public class CMD {
	private File defaultDir;
	private BufferedReader userIn;
	private PrintStream userOut;
	public CMD(String defaultDir) {
		super();
		this.defaultDir = new File(defaultDir);
		this.userIn = new BufferedReader(new InputStreamReader(System.in));
		this.userOut = new PrintStream(System.out);
	}
	
	public void run() throws IOException{
		String line,syntax,param,res;
		StringTokenizer st;
		QUIT:
			while(true) {
				line = "";
				syntax="";
				param= "";
				res= "";
				getDefaultDir();
				line = this.userIn.readLine();
				
				st= new StringTokenizer(line);
				
				if(line.isBlank()) continue;
				
				syntax= st.nextToken();
				param= line.substring(syntax.length()).trim();
				
				switch (syntax.toUpperCase()) {
				case "EXIT":
					break QUIT;
				case "DIR":
					res= dir();
					break;
				case "CD":
					res= cd(param);
					break;
				case "DEL":
					res= del(param);
					break;
				default:
					res= "'"+ syntax + "'"
					+"is not recognized as an internal or external command,\r\n"
							+"operable program or batch file.\n";
					break;
				}
				this.userOut.println(res);
				
			}
		
	}

	private String del(String param) {
		if(param.isBlank())
		return "The syntax of the command is incorrect.\n";
		
		File delFile = new File(this.defaultDir,param);
		
		if(!delFile.exists())
			return "Could Not Find"
					+this.defaultDir.getAbsolutePath()
					+"\\"+ param;
		
		boolean result = deleteFunc(delFile);
		return result? "Deleted": "Error Delete";
	}

	private boolean deleteFunc(File delFile) {
		if(delFile.isDirectory()) {
			File [] files = delFile.listFiles();
			
			if(files!= null) {
				for(File f: files) {
					if(!deleteFunc(f))
						return false;
				}
			}
		}
		return delFile.delete();
	}

	private String cd(String param) throws IOException {
		if(param.isBlank())
		return this.defaultDir.getAbsolutePath()+"\n";
		
		File cdFile = new File(param);
		
		if(!cdFile.isAbsolute()) {
			cdFile = new File(defaultDir, param);
		}
		cdFile = cdFile.getCanonicalFile();
		if(cdFile.exists()&& cdFile.isDirectory()) {
			this.defaultDir = cdFile;
			return"";
		}
		return "The system cannot find the path specified.\n";
	}

	private String dir() {
		StringBuilder fileName = new StringBuilder();
		StringBuilder folderName = new StringBuilder();
		
		File[] files = this.defaultDir.listFiles();
		
		if(files != null) {
			for(File f : files) {
				if(f.isDirectory()) {
					folderName.append(f.getName().toUpperCase()).append("\n");
				}
				if(f.isFile()) {
					fileName.append(f.getName().toUpperCase()).append("\n");
				
				}
				
			}
		}
		folderName.append(fileName);

		return folderName.toString();
	}

	private void getDefaultDir() {
		this.userOut.print(this.defaultDir.getAbsolutePath()+">");
		
	}
	public static void main(String[] args) throws IOException {
		 String defaultDir =
			        "D:\\Lecturer\\LapTrinhMang\\Workspace";

			    CMD cmd = new CMD(defaultDir);

			    cmd.run();
	}
	

}
