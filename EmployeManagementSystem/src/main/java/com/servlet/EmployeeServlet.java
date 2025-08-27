package com.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.dao.DBConnection;
import com.dao.EmployeeDAO;
import com.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EmployeeDAO dao;
	public void init() {
		try {
			Connection con=DBConnection.getconnection();
			dao=new EmployeeDAO(con);
		}catch(Exception e) {
			e.printStackTrace();
		}
			
	}

   
    public EmployeeServlet() {
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		String action=request.getParameter("action");
		 if (action == null || action.isEmpty()) {
	            action = "list";
	        }
		try {
			switch(action) {
			case "new":
			//show add form
                request.getRequestDispatcher("add-employe.jsp").forward(request, response);
                break;
			case "edit":
				showEditform(request, response);
                break;
			case "delete":
                deleteEmployee(request, response);
                break;
			
			default://list
				listEmployees(request,response );
				break;
			}

			}catch(Exception e) {
				throw new ServletException(e);
				}
			}

		
		

	private void deleteEmployee(HttpServletRequest request, HttpServletResponse response) throws IOException, ClassNotFoundException, SQLException {
		 int id = Integer.parseInt(request.getParameter("id"));
	        dao.deleteEmployee(id);
	        response.sendRedirect("EmployeeServlet");
		
	}


	//handle post (insert new employe)
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//doGet(request, response);
		String action=request.getParameter("action");
		try {
			if("insert".equals(action)) {
				insertEmployee(request ,response);
			}else if ("update".equals(action)) {
                updateEmployee(request, response);
			}
                else {
				 doGet(request, response); //fallback
			}
			}catch(Exception e) {throw new ServletException(e);
		
		}
	}


		private void insertEmployee(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException, SQLException{
			String name=request.getParameter("name");
			String email=request.getParameter("email");
			double salary=Double.parseDouble(request.getParameter("salary"));
			Employee e=new Employee();
			e.setName(name);
			e.setEmail(email);
			e.setSalary(salary);
			dao.addEmployee(e);
			response.sendRedirect("EmployeeServlet");
			
		}
		private void showEditform(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException, SQLException{
			int id = Integer.parseInt(request.getParameter("id"));
		    Employee emp = dao.getEmployeeById(id);
		    request.setAttribute("employee", emp);
		    request.getRequestDispatcher("edit-employe.jsp").forward(request, response);
			
		}

		private void updateEmployee(HttpServletRequest req, HttpServletResponse res) throws Exception {
		    int id = Integer.parseInt(req.getParameter("id"));
		    String name = req.getParameter("name");
		    String email = req.getParameter("email");
		    double salary = Double.parseDouble(req.getParameter("salary"));

		    Employee e = new Employee();
		    e.setId(id);
		    e.setName(name);
		    e.setEmail(email);
		    e.setSalary(salary);

		    dao.updateEmployee(e);
		    res.sendRedirect("EmployeeServlet"); // back to LIST
		}
		


		//list employee
		private void listEmployees(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException, SQLException{
			List<Employee>list=dao.getallEmployess();
			request.setAttribute("listEmployees", list);
	        request.getRequestDispatcher("list-employes.jsp").forward(request, response);
		}
		
	}


	
