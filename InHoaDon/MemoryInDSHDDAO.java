package InHoaDon;

import java.util.ArrayList;

import QuanLiKhachSan.HoaDon;
import QuanLiKhachSan.MemoryHDDatabase;

public class MemoryInDSHDDAO implements InDSHDDAO {
	
	public ArrayList<HoaDon> getAllHD(){
		return MemoryHDDatabase.getAll();
	}

}