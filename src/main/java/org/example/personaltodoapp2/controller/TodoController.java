package org.example.personaltodoapp2.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.personaltodoapp2.model.Todo;
import org.example.personaltodoapp2.repository.TodoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/todos")
public class TodoController {
    private final TodoRepository todoRepository;
    @GetMapping
    public String list(Model model, HttpSession session) {
        String owner = (String) session.getAttribute("owner");
        if(owner==null){
            return "redirect:/";
        }
        model.addAttribute("owner", owner);
        model.addAttribute("todos", todoRepository.findAll());
        return "todo-list";
    }
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "todo-form";
    }
    @PostMapping("/add")
    public String saveTodo(@Valid @ModelAttribute Todo todo, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "todo-form";
        }
        todoRepository.save(todo);
        return "redirect:/todos";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Todo todo = todoRepository.findById(id).orElseThrow();
        model.addAttribute("todo", todo);
        return "todo-form";
    }
    @PostMapping("/update")
    public String update(@Valid Todo todo, BindingResult bindingResult){
        if (bindingResult.hasErrors()) {
            return "todo-form";
        }
        todoRepository.save(todo);
        return "redirect:/todos";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        todoRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Xóa thành công");
        return "redirect:/todos";
    }
}
