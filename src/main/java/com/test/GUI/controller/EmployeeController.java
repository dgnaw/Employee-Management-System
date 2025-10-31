package com.test.GUI.controller;
import java.util.List;
import java.util.Optional;

import com.test.GUI.entity.Department;
import com.test.GUI.entity.Employee;
import com.test.GUI.entity.Position;
import com.test.GUI.service.DepartmentService;
import com.test.GUI.service.EmployeeService;
import com.test.GUI.service.PositionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private PositionService positionService;

    @ModelAttribute("departments")
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    // Phương thức này sẽ tự động thêm danh sách positions vào model cho mọi request
    @ModelAttribute("positions")
    public List<Position> getAllPositions() {
        return positionService.getAllPositions();
    }

    @GetMapping({"/showEmployees", "/list", "/" })
    public String showEmployees(Model model){
        model.addAttribute("employees", employeeService.getAllEmployees());

        if (!model.containsAttribute("employee")) {
            model.addAttribute("employee", new Employee());
        }
        model.addAttribute("showUpdateModal", false);
        return "list-employees";
    }

    @PostMapping("/saveEmployee")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){ /*ModelAttribute dùng để nhận dữ liệu từ form HTML và gán
    vào 1 đối tượng Java -> gửi dữ liệu sang view trước khi view được render
    */
        boolean isNew = employee.getId() == null;

        Optional<Employee> existingEmployee = employeeService.findByEmail(employee.getEmail());
        if (existingEmployee.isPresent()) {
            if (isNew){
                bindingResult.rejectValue("email", "email.exists", "Email đã tồn tại trong hệ thống!");
            }else if (!existingEmployee.get().getId().equals(employee.getId())) {
                bindingResult.rejectValue("email", "email.exists", "Email đã thuộc về 1 nhân viên khác!");

            }
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("employees", employeeService.getAllEmployees());
            if (isNew){
                model.addAttribute("showUpdateModal", false);
            }else{
                model.addAttribute("showUpdateModal", true);
            }
            return "list-employees"; // Luôn trả về trang chính
        }

        employeeService.saveEmployee(employee);

        if (isNew){
            redirectAttributes.addFlashAttribute("message", "Thêm nhân viên thành công!");
            redirectAttributes.addFlashAttribute("toastType", "success");
        }else{
            redirectAttributes.addFlashAttribute("message", "Cập nhật nhân viên thành công!");
            redirectAttributes.addFlashAttribute("toastType", "info");
        }
        return "redirect:/list";
    }

    @GetMapping("/showUpdateForm")
    public String showUpdateForm(@RequestParam Long employeeId, Model model, RedirectAttributes redirectAttributes){
        Employee employee = employeeService.getEmployeeById(employeeId);
        if (employee == null) {
            // Nếu không tìm thấy, báo lỗi và quay về trang danh sách
            redirectAttributes.addFlashAttribute("message", "Không tìm thấy nhân viên với ID: " + employeeId);
            redirectAttributes.addFlashAttribute("toastType", "danger");
            return "redirect:/list";
        }
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("employee", employee); // Nạp employee cần update
        model.addAttribute("showUpdateModal", true); // Đặt cờ để JS mở modal
        return "list-employees";
    }

    @GetMapping("/deleteEmployee")
    public String deleteEmployee(@RequestParam Long employeeId, RedirectAttributes redirectAttributes){
        employeeService.deleteEmployee(employeeId);
        redirectAttributes.addFlashAttribute("message", "Xóa nhân viên thành công!");
        redirectAttributes.addFlashAttribute("toastType", "danger");
        return "redirect:/list";
    }
}
