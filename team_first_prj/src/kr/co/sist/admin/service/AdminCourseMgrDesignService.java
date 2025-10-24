package kr.co.sist.admin.service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import kr.co.sist.admin.dao.AdminCourseMgrDesignDAO;
import kr.co.sist.admin.dao.AdminProfMgrDAO;
import kr.co.sist.admin.dto.CourseMgrDTO;
import kr.co.sist.admin.dto.ProfDTO;

public class AdminCourseMgrDesignService {

	public List<CourseMgrDTO> searchAllCourse( ){
		List <CourseMgrDTO> list = new ArrayList<CourseMgrDTO>();
		
		AdminCourseMgrDesignDAO acmdDAO= AdminCourseMgrDesignDAO.getInstance();
		
		try {
			list=acmdDAO.selectAllCourse();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}//end catch
		
		return list;
	}//searchAllCourse
	
	public ProfDTO searchProfessor(int ProfNum) {
		ProfDTO pDTO = null;
		
		AdminProfMgrDAO apDAO = AdminProfMgrDAO.getInstance();
		try {
			
			pDTO=apDAO.selectProfessor(ProfNum);
			
		}catch (IOException e) {
			e.printStackTrace();
		}catch (SQLException e) {
			e.printStackTrace();
		}//end catch
		
		return pDTO;
		
	}//searchProfessor
	
	public List<CourseMgrDTO> searchCourse(int Coursenum) {
		
		CourseMgrDTO cmDTO = null;
		List<CourseMgrDTO> list = new ArrayList<CourseMgrDTO>();
		AdminCourseMgrDesignDAO acmdDAO = AdminCourseMgrDesignDAO.getInstance();
		try {
			
			list=acmdDAO.selectCourse(Coursenum);
			
		}catch (IOException e) {
			e.printStackTrace();
		}catch (SQLException e) {
			e.printStackTrace();
		}//end catch
		
		return list;
		
	}//searchProfessor
	
}//class