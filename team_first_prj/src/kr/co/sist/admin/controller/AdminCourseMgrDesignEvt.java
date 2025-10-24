package kr.co.sist.admin.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import kr.co.sist.admin.dto.CourseMgrDTO;
import kr.co.sist.admin.service.AdminCourseMgrDesignService;
import kr.co.sist.admin.view.AdminCourseMgrDesign;

public class AdminCourseMgrDesignEvt extends WindowAdapter implements ActionListener,MouseListener{
	
	private AdminCourseMgrDesign acmd;
	private AdminCourseMgrDesignService acmds;
	private List<CourseMgrDTO> listCourseData;
	private int selectedNum =-1;
	
	
	public AdminCourseMgrDesignEvt(AdminCourseMgrDesign acmd) {
		this.acmd=acmd;
		acmds= new AdminCourseMgrDesignService();
		searchAllProcess();
	}//AdminCourseMgrDesignEvt
	
	@Override
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == acmd.getJbtnSearch()) {
			System.out.println("과정 관리 - 검색");
			searchProcess();
		}//end if 
		if(ae.getSource() == acmd.getJbtnModify()) {
			System.out.println("과정 관리 - 수정");
			modifyProcess();
		}//end if 
		if(ae.getSource() == acmd.getJbtnAdd()) {
			System.out.println("과정 관리 - 과정추가");
			addProcess();
		}//end if 
		if(ae.getSource() == acmd.getJbtnDelete()) {
			System.out.println("과정 관리 - 삭제");
			deleteProcess();
		}//end if 
		if(ae.getSource() == acmd.getJbtnClose()) {
			closeProcess();
		}//end if 
	}//actionPerformed
	@Override
	public void windowClosing(WindowEvent we) {
		acmd.dispose();
	}//windowClosing
	
	public void closeProcess() {
		acmd.dispose();
	}//closeProcess
	
	@Override
	public void mouseClicked(MouseEvent me) {
		//1. 왼 2. 휠 3. 오른쪽
		switch(me.getButton()) {
		case MouseEvent.BUTTON1 : //왼쪽버튼 클릭
			try {
				searchOneMember();//DB연동
			}catch (NumberFormatException nfe) {
				JOptionPane.showMessageDialog(acmd, "뎨둉합니다 😜 회원정보가 없습니다.");
			}//end catch
			
			}//end switch
		
	}//mouseClicked
	
	public void clickOneCourse() {
		DefaultTableModel dtm = acmd.getDtmAdminCouresMgr();
		JTable jt = acmd.getJtAdminCourseMgr();
		
		int selectedCourse= jt.getSelectedRow();
		
		int CoursesNum =0;
	}//clickOneCourse
	
	
	public void searchAllProcess() {
		List<CourseMgrDTO> listCourseData = acmds.searchAllCourse();
		
		
		this.listCourseData = listCourseData;
		DefaultTableModel dtmAdminCouresMgr=acmd.getDtmAdminCouresMgr();
		
		dtmAdminCouresMgr.setRowCount(0);
		String[] rowData=null;
		
		String currentCoure="";
		
		
		for(CourseMgrDTO cmDTO : listCourseData) {
			rowData=new String[7];
			rowData[0]=String.valueOf(cmDTO.getCourseCode());
			rowData[1]=cmDTO.getCourseName();
			rowData[2]=String.valueOf(cmDTO.getProfNum());
			rowData[3]=cmDTO.getProfName();
			rowData[4]=String.valueOf(cmDTO.getCourseStartDate());
			rowData[5]=String.valueOf(cmDTO.getCourseEndDate());
			rowData[6]=String.valueOf(cmDTO.getCourseInputDate());
			
			dtmAdminCouresMgr.addRow(rowData);
		}//end for 
	}//searchAllProcess
	
	public void searchProcess() {
		DefaultTableModel dtm = acmd.getDtmAdminCouresMgr();
		JTable jt = acmd.getJtAdminCourseMgr();
		
		int selectedRow = jt.getSelectedRow();
		
//		CourseMgrDTO list = acmds.searchCourse(selectedRow);
		
		
		
	}//searchProcess
	
	public void addProcess() {
		
	}//addProcess
	
	public void modifyProcess(){
		
	}//modifyProcess
	
	public void deleteProcess(){
		
	}//deleteProcess
	

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	
}//class
