package in.rajeswari.todoapp.controllar;

import in.rajeswari.todoapp.entity.Todoentity;
import in.rajeswari.todoapp.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Controller
@RequiredArgsConstructor
public class Todocontroller {

    private final TodoRepository todoRepository;



    @GetMapping({"","/","/home"})
    public String showHomePage(Model model){

 model.addAttribute("todos",
                todoRepository.findAll());


        return "index";
    }
@PostMapping("/add")
public String add(@RequestParam String title)
{
    Todoentity newTodo=Todoentity.builder()
            .title(title)
            .completed(false)
            .build();
    todoRepository.save(newTodo);
    return "redirect:/";
}
@GetMapping("/update/{id}")
public String update(@PathVariable Long id){
        Todoentity existingToDo =todoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("to do not found: "+id));
        existingToDo.setCompleted(true);
        todoRepository.save(existingToDo);
        return "redirect:/";
}

@GetMapping("/delete/{id}")
public String delete(@PathVariable Long id)
{
    Todoentity existingToDo =todoRepository.findById(id)
            .orElseThrow(()-> new RuntimeException("to do not found: "+id));

    todoRepository.delete(existingToDo);
    return "redirect:/";
}



}


