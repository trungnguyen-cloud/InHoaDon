package InHoaDon;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import QuanLiKhachSan.HDGio;
import QuanLiKhachSan.HDNgay;
import QuanLiKhachSan.HoaDon;

public class InDSHDControl {
	private InDSHDDAO inDSHDDAO = null;
	private TableDSHDGUI tableDSHDGUI = null;
	
	
	
	public InDSHDControl(InDSHDDAO inDSHDDAO, TableDSHDGUI tableDSHDGUI) {
		this.inDSHDDAO = inDSHDDAO;
		this.tableDSHDGUI = tableDSHDGUI;
	}



	public void execute() {
		
		ArrayList<HoaDon> ds = null;
		try {
			ds =  inDSHDDAO.getAllHD();
		}catch(FileNotFoundException fNFE) {
			ResData resError = new ResData();
			resError.message = "Không tìm thấy file Database!!\n"+
			fNFE.getMessage();
			return;
		}
		
		ArrayList<ResItem> resList  = null;
		ResData resData = new ResData();
		
		
		if(ds != null) {
			resList = convertToRes(ds);
			resData.resList = resList;
		}else {
			resData.message = "Danh sách rỗng!!!";
		}
			
		
	}
	
	private ArrayList<ResItem> convertToRes(ArrayList<HoaDon> dsHD){
		ArrayList<ResItem> resList = new ArrayList<ResItem>();
		for(HoaDon hd: dsHD) {
			ResItem item = new ResItem();
			item.maHD = String.valueOf(hd.getMaHD());
			item.tenKH = hd.getTenKH();
			item.maPhong = hd.getMaPhong();
			item.donGia = String.valueOf(hd.getDonGia());
			if(hd instanceof HDNgay) {
			}
			
			resList.add(item);
			
		}
		
		return resList;
	}

}