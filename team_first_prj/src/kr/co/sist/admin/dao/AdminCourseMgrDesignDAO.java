package kr.co.sist.admin.dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import kr.co.sist.admin.dto.CourseMgrDTO;
import kr.co.sist.admin.dto.StudentDTO;
import kr.co.sist.login.dao.GetConnection;

public class AdminCourseMgrDesignDAO {
	private static AdminCourseMgrDesignDAO acmdDAO;
	
	public static AdminCourseMgrDesignDAO getInstance() {
		if(acmdDAO==null) {
			acmdDAO=new AdminCourseMgrDesignDAO();
		}//endif
		return acmdDAO;
	}//AdminCourseMgrDesignDAO

	public List<CourseMgrDTO> selectAllCourse() throws SQLException,IOException{
		CourseMgrDTO pcDTO = null;
		
		List<CourseMgrDTO> list = new ArrayList<CourseMgrDTO>();
		
		Connection con = null;
		PreparedStatement pstmt= null;
		ResultSet rs = null;
		
		GetConnection gc = GetConnection.getInstance();
		try {
			con=gc.getConn();
			StringBuilder selectCourse= new StringBuilder();
			selectCourse
			.append("select c.COURSE_CODE,c.COURSE_NAME||CASE WHEN  c.COURSE_ENDDATE-c.COURSE_STARTDATE >0 THEN '(진행)' ELSE '(종료)'  END as COURSE_NAME")
			.append(", p.PROF_NUM,p.PROF_NAME, c.COURSE_STARTDATE, c.COURSE_ENDDATE, c.COURSE_INPUTDATE")
			.append("	from COURSE c,PROFESSOR p		")
			.append("where (c.PROF_NUM=p.PROF_NUM )and (PROF_DEL_FLAG='N'and COURSE_DEL_FLAG='N')")
			.append("order by p.PROF_NAME asc");

			pstmt = con.prepareStatement(selectCourse.toString());
			
			rs=pstmt.executeQuery();
			
			while(rs.next()) {
				
				
				pcDTO = new CourseMgrDTO();
				

				pcDTO.setCourseCode(rs.getInt("COURSE_CODE"));
				pcDTO.setCourseName(rs.getString("COURSE_NAME"));
				pcDTO.setProfNum(rs.getInt("PROF_NUM"));
				pcDTO.setProfName(rs.getString("PROF_NAME"));
				pcDTO.setCourseStartDate(rs.getDate("COURSE_STARTDATE"));
				pcDTO.setCourseEndDate(rs.getDate("COURSE_ENDDATE"));
				pcDTO.setCourseInputDate(rs.getDate("COURSE_INPUTDATE"));
		
				list.add(pcDTO);
			}//end while
		}finally {
			gc.dbClose(con, pstmt, rs);
		}//end finally
				
		return list;
	}//selectAllCourse	
	
	public List<CourseMgrDTO> selectCourse(int courseCode) throws SQLException, IOException {
		//과정명으로 검색하고 선택하는 경우
		//테이블에서 클릭을 해서 왼쪽으로 출력하는 경우 
		CourseMgrDTO cmDTO=null;
		
		List<CourseMgrDTO> list = new ArrayList<CourseMgrDTO>();
		
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs= null;
		
		GetConnection gc = GetConnection.getInstance();
		try {
			con=gc.getConn();
			StringBuilder selectCourse = new StringBuilder();
			selectCourse
			.append("select c.COURSE_CODE,c.COURSE_NAME||CASE WHEN  c.COURSE_ENDDATE-c.COURSE_STARTDATE >0 THEN '(진행)' ELSE '(종료)'  END as COURSE_NAME")
			.append(", p.PROF_NUM,p.PROF_NAME, c.COURSE_STARTDATE, c.COURSE_ENDDATE, c.COURSE_INPUTDATE")
			.append("from COURSE c,PROFESSOR p")
			.append("where (c.PROF_NUM=p.PROF_NUM )and (PROF_DEL_FLAG='N'and COURSE_DEL_FLAG='N') and c.COURSE_CODE=?");
		
			pstmt= con.prepareStatement(selectCourse.toString());
			rs=pstmt.executeQuery();
			
			while(rs.next()) {
				cmDTO=new CourseMgrDTO();
				cmDTO.setCourseCode(rs.getInt("COURSE_CODE"));
				cmDTO.setCourseName(rs.getString("COURSE_NAME"));
				cmDTO.setProfNum(rs.getInt("PROF_NUM"));
				cmDTO.setProfName(rs.getString("PROF_NAME"));
				cmDTO.setCourseStartDate(rs.getDate("COURSE_STARTDATE"));
				cmDTO.setCourseEndDate(rs.getDate("COURSE_ENDDATE"));
				cmDTO.setCourseInputDate(rs.getDate("COURSE_INPUTDATE"));
			}//
		}finally {
			gc.dbClose(con, pstmt, rs);
		}//end finally
		
		
		
		return list; 
	}//selectCourse
}//class


