package com.example.demo.controller;
import com.example.demo.reposetory.ComposeRepo;
import com.example.demo.reposetory.CreatePostRepo;
import com.example.demo.reposetory.EmployeeRepo; 

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Compose;
import com.example.demo.entity.CreatePost;
import com.example.demo.entity.Employee;
import com.example.demo.service.HrService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@Controller
public class HrController {
	@Autowired
	private HrService service;
	@Autowired
	private CreatePostRepo createPostRepo;
	@Autowired
	private EmployeeRepo employeeRepo;
	@Autowired
	private ComposeRepo composerRepo;
	private ListCrudRepository<Compose, Integer> composeRepo;
	 @GetMapping("/login")
	
	public String login() {
		 return "login";
		
	}
	 @GetMapping("/forgot-password")
		
		public String forgotPassword() {
			 return "forgot-password";
			
		}

	 @GetMapping("/home")
	 
public String home(@RequestParam("username") String username,
                   @RequestParam("password") String password,
                   Model model,
                   HttpSession session) {

    String empId = username.substring(3);
    Employee employee = employeeRepo.findByIdAndPassword(
            Integer.parseInt(empId), password);

    if (employee == null) {
        model.addAttribute("error", true);
        return "login";
    }

    session.setAttribute("userId", employee.getId());
    session.setAttribute("name", employee.getEmployeeName());
    session.setAttribute("desg", employee.getDesignation());

    if ("USER".equals(employee.getRole())) {
        return "redirect:/user-dashboard";
    }

    List<Compose> list = composeRepo.findAll();
    list.forEach(k -> {
        employeeRepo.findById(k.getParentUkid())
                .ifPresent(e -> k.setPosition(e.getDesignation()));
    });

    model.addAttribute("statusList", list);
    return "dash-board";
}

		
		//public String home(@RequestParam("username") String username,@RequestParam("password") String password, Model model,HttpSession session) { 
		 //String empId = username.substring(3); 
		 //Employee employee = employeeRepo.findByIdAndPassword(Integer.parseInt(empId),password);
		// if(employee != null) { 
			// model.addAttribute("error", false); 
			// session.setAttribute("name", employee.getEmployeeName());
			// session.setAttribute("desg", employee.getDesignation());
			// if(employee.getRole().equals("USER")) {
			 
			//  return "redirect:/user-dashboard";
			// }
		// else  if(employee.getRole().equals("ADMIN")) {
			//  List<Compose> findAll = composeRepo.findAll();
			// findAll.stream()
			// .forEach(k ->{
				// int id=k.getParentUkid();
				// String designation = employeeRepo.findById(id).get().getDesignation();
				// k.setPosition(designation);
			// });
			// model.addAttribute("statusList",findAll);
			// return "dash-board"; } 
		// }else {
			// return "redirect:/login";
		// }else {
			// model.addAttribute("error", true); 
			// return "login"; 
		 //} }
	 
		 @GetMapping("/dash-board")
			
			public String dashBord() {
				 return "dash-board";
				
			
	 }
		// @GetMapping("/add-employee")
			
		//	public String addEmployee() {
			//	 return "add-employee";
		 @GetMapping("/add-employee")
        public String addEmployee(Model model) {
    model.addAttribute("employee", new Employee());
    return "add-employee";


				
			
	 }
		 @GetMapping("/all-employee")
			
			public String allEmployee(Model model) {
			 List<Employee> allEmployee= service.getAllEmployee();
			 model.addAttribute( "allEmployee", allEmployee);
			 
			 //get all record
				 return "all-employee";
				
			
	 }
		 @GetMapping("/create-post")
			
			public String createPost(Model model) {
			 List<CreatePost> findAll = createPostRepo.findAll();
			 model.addAttribute("post", findAll);
				 return "create-post";
				
			
	 }
		 @GetMapping("/status")
			
			public String status( Model model) {
			 List<Compose> findAll = composeRepo.findAll();
			 findAll.stream()
			 .forEach(k ->{
				 int id=k.getParentUkid();
				 String designation = employeeRepo.findById(id).get().getDesignation();
				 k.setPosition(designation);
			 });
			 model.addAttribute("statusList",findAll);
				 return "status";
				
			
	 }
		 @GetMapping("/my-profile")
			
			public String myProfile(HttpSession session,Model model) {
			 Object attribute = session.getAttribute("userId");
			 int userId = Integer.parseInt(attribute.toString());
			 Employee employee = employeeRepo.findById(userId).get();
			 model.addAttribute("employee", employee);
				 return "my-profilee";
				
			
	 } 
		 @GetMapping("/setting")
			
			public String setting() {
				 return "setting";
				
			
	 }
		@PostMapping("/save-employee")
		public String saveEmployee(@Valid @ModelAttribute Employee employee,BindingResult result,Model model) { 
			if(result.hasErrors()) {
				model.addAttribute("employee", employee);
				 return "add-employee";
			}
			employee.setPassword(employee.getDateOfBirth());
			Employee save=service.addEmployee(employee);
			return "redirect:/all-employee";
		 }
		@PostMapping("/save-post")
		public String savePost(@ModelAttribute CreatePost createPost) {
			createPost.setAddedDate(new Date().toString());
			//createPost.setAddedDate(LocalDateTime.now().toString());
			CreatePost addPost = service.addPost(createPost);
			return "redirect:/create-post";
		 }
		@PostMapping("/update-password")
	public String updatePassword(@RequestParam("password") String password,@RequestParam("newpassword1") String newpassword1,@RequestParam("newpassword2")String newPassword2, Model model,HttpSession session) { 
Object attribute = session.getAttribute("userId");
			 int userId = Integer.parseInt(attribute.toString());
			 Employee employee = employeeRepo.findByIdAndPassword(userId,password);
		 if(employee != null && newpassword1.equals(newPassword2)) { 
			 employee.setPassword(newPassword2);
			 employeeRepo.save(employee);
			  model.addAttribute("error", false);
		 } else {
			 model.addAttribute("error", true); 
			return "redirect:/setting"; } 
		 
				return "redirect:/login";
		
		
		}
		@GetMapping("/edit-record")
		
		public String edit(@RequestParam("id") int id,Model model) { 
		Employee employee = employeeRepo.findById(id).get();
		model.addAttribute("employee", employee);
			  return "setting";
		}
		@PostMapping("/edit-employee")
		public String updateRecord(@ModelAttribute Employee employee) {
			 int id = employee.getId();
			 Employee getEmp = employeeRepo.findById(id).get();
			  if(employee != null) { 
				 employeeRepo.save(employee);
			  }
			 
				 	return "redirect:/all-employee";
		}
		@PostMapping("/deleteRecord-byId")
		public String deleteRecordById(@RequestParam("id") int id) { 
			employeeRepo.deleteById(id);
		
			return "redirect:/all-employee";
		}
		@GetMapping("/user-dashboard")
			
			public String userDashBord( Model model,HttpSession session) {
			Object attribute = session.getAttribute("userId");
			int userId = Integer.parseInt(attribute.toString());
			 List<Compose> findAll = composeRepo.findByParentUkid(userId);
			 findAll.stream()
			 .forEach(k ->{
				 int id=k.getParentUkid();
				 String designation = employeeRepo.findById(id).get().getDesignation();
				 k.setPosition(designation);
			 });
			 model.addAttribute("statusList",findAll);
				 return "user-dash-board";
				
			
	 }
		 @GetMapping("/user-profile")
			
			public String userProfile(HttpSession session,Model model) {
			 Object attribute = session.getAttribute("userId");
			 int userId = Integer.parseInt(attribute.toString());
			 Employee employee = employeeRepo.findById(userId).get();
			 model.addAttribute("employee", employee);
				 return "user-profilee";
				
			
	 } 
		 @GetMapping("/user-setting")
			
			public String userSetting() {
				 return "user-setting";
				
			
	 }
		 @GetMapping("/user-compose")
			
			public String compose() {
				 return "user-compose";
				
			
	 }
		 @GetMapping("/compose")
		public String addCompose(@RequestParam("subject") String subject,@RequestParam("text") String text, Model model,HttpSession session) { 

		Object attribute = session.getAttribute("userId");
			 int userId = Integer.parseInt(attribute.toString());
			 Employee employee = employeeRepo.findById(userId).get();
			 Compose com = new Compose();
			 com.setEmpName(employee.getEmployeeName());
			 com.setSubject(subject);
			 com.setText(text);
			 com.setParentUkid(userId);
			 com.setStatus("PENDING");
			 com.setAddedDate(new Date().toString());
		CrudRepository<Compose, Integer> composeRepo;
		Compose save = composeRepo.save(com);
			 
				return "redirect:/user-compose";
				
			
	 }
		  @GetMapping("/approve-byId")
		  	public String appeove(@RequestParam("id") int id,@RequestParam("type") String type, Model model,HttpSession session) { 
             CrudRepository<Compose, Integer> composeRepo;
			Compose compose = composeRepo.findById(id).get();
             compose.setStatus(type);
			composeRepo.save(compose);
				return "redirect:/status";
		 
		} }



