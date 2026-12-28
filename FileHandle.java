package Lab_1;

import java.io.File;

public class FileHandle {
// 1. xoá file/ folder
// 2. in ra danh sách các đường dẫn đầy đủ của các file có phần mở rộng cho
// trước trong 1 đường dẫn cho trước
	public static boolean deleteFileOrFolder(String path) {
		File file = new File(path);
		if (!file.exists())
			return false;
		if (file.isFile()) {
			file.delete();
			return true;
		}
		if (file.isDirectory()) {
			File[] listFile = file.listFiles();
			if (listFile != null) {
				for (File f : listFile) {
					deleteFileOrFolder(file.getAbsolutePath());
				}
			}
			file.delete();
			return true;
		}
		return false;
	}

	public static void findFileByExts(String path, String ext) {
		File file = new File(path);
		if (!file.exists()) {
			System.out.println("file không tồn tại");
			return;
		}
		if (file.isFile() && file.getName().endsWith(ext)) {
			System.out.println(file.getAbsolutePath());
			return;
		}
		if (file.isDirectory()) {
			File[] files = file.listFiles();
			if (files != null) {
				for (File f : files) {
					if (f.getName().endsWith(ext)) {
						System.out.println(f.getAbsolutePath());
					}
				}
			}
		}
	}

	public static void main(String[] args) {
		String path = "D:\\workspace\\Nam_3_Hoc_Ki_1\\New folder";
		deleteFileOrFolder(path);
		String pahth = "D:\\Tài liệu học\\project_1";
		String ext = "docx";
		findFileByExts(pahth, ext);
	}
}
