package InHoaDon;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import QuanLiKhachSan.HoaDon;

public interface InDSHDDAO {
	
	ArrayList<HoaDon> getAllHD() throws FileNotFoundException;

}