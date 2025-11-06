package InHoaDon;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;

import QuanLiKhachSan.HoaDon;

public class FileInDSHDDAO implements InDSHDDAO {
	private String fileName;

	public FileInDSHDDAO(String fileName) {
		this.fileName = fileName;
	}

	@Override
	public ArrayList<HoaDon> getAllHD() throws FileNotFoundException {
		ArrayList<HoaDon> listHD = null;
		HashMap<Integer, HoaDon> memoryDB = null;
		if(memoryDB != null) {
			listHD = new ArrayList<HoaDon>(memoryDB.values());
		}
		
		return listHD;
	}

	private HashMap<Integer, HoaDon> getFromFile() throws FileNotFoundException {
		HashMap<Integer, HoaDon> memoryDB = null;

		File file = new File(fileName);
		FileInputStream fileIn;
		fileIn = new FileInputStream(file);
		ObjectInputStream oIn;
		try {
			oIn = new ObjectInputStream(fileIn);
			memoryDB = (HashMap<Integer, HoaDon>) oIn.readObject();

			fileIn.close();
			oIn.close();
		} catch (IOException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return memoryDB;
	}

}