package control;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.allDAO;
import dao.deptDAO;
import dao.empDAO;
import dto.allDTO;
import dto.deptDTO;
import dto.empDTO;

/**
 * Servlet implementation class Controller
 */
@WebServlet("/")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//오라클의 emp, dept 테이블에 대한 관리 프로그램을 DAO,DTO,서블릿,JSP를 사용하여 MVC 모델로 만들어 보세요.
//1.네비게이션 바에 메뉴 만들기
//2.사원 목록 보기( 사원 정보와 부서 정보 함께 보기)
//3.부서 등록 및 수정, 삭제 기능
//4.사원 등록 및 수정, 삭제 기능
		
//1. 했고 
//2.사원,부서 합친 리스트 만들어서 보여주기
//3.부서 리스트 만들고 부서등록 하는 버튼,삭제, 수정
//4.사원 리스트 만들고 사원등록 하는 버튼,삭제, 수정
		
		String view = null;
		String uri = request.getRequestURI();		//getRequestURI() : URI를 가져오는것
		String conPath = request.getContextPath();	//getContextPath() : 프로젝트문자열만 가져옴
		String com = uri.substring(conPath.length());	//uri에 문자열중 compath문자열만 잘라서 보여줌
		
			
		if (com.equals("/main") || com.equals("/")) {
			view = "main.jsp";

		}else if (com.equals("/alllist")) {
			allDAO adao = new allDAO();
			List<allDTO> alist = adao.select_aList();
			request.setAttribute("alist", alist);
			view = "alllist.jsp";
			
		}else if (com.equals("/emplist")) {
			empDAO edao = new empDAO();
			List<empDTO> elist = edao.select_eList();
			request.setAttribute("elist", elist);
			view = "emplist.jsp";
			
		}else if (com.equals("/deptlist")) {
			deptDAO ddao = new deptDAO();
			List<deptDTO> dlist = ddao.select_dList();
			request.setAttribute("dlist", dlist);
			view = "deptlist.jsp";
		}else if (com.equals("/insertForm")) {
			int num = Integer.parseInt(request.getParameter("num"));
			if(num == 1) {
				view = "redirect:dinsertForm.jsp";
			}else if(num==2) {
				view = "redirect:einsertForm.jsp";
			}else if(num==3) {
				view = "redirect:ainsertForm.jsp";
			}
			
		}else if (com.equals("/insert")) {
			int num = Integer.parseInt(request.getParameter("num"));
			if(num==1) {
				int deptno = Integer.parseInt(request.getParameter("deptno"));
				String dname = request.getParameter("dname");
				String loc = request.getParameter("loc");
				deptDAO ddao = new deptDAO();
				ddao.insertOne(new deptDTO(deptno, dname, loc));
				view = "redirect:deptlist";
			}else if(num == 2) {
				int empno = Integer.parseInt(request.getParameter("empno"));
		        String ename = request.getParameter("ename");
		        String job = request.getParameter("job");
		        String mgr = request.getParameter("mgr");
		        String hiredate = request.getParameter("hiredate");
		        String sal = request.getParameter("sal");
		        String comm = request.getParameter("comm");
		        String deptno = request.getParameter("deptno");
		        empDAO edao = new empDAO();
		        edao.insertOne(new empDAO(empno, ename, job,mgr,hiredate,sal,comm,deptno));
				view = "redirect:emplist";
			}
		}
		
		
		
		if (view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
