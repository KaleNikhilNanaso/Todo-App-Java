package TodoApp.Java.Todo_App.Java.Api;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import TodoApp.Java.Todo_App.Java.Model.TodoModel;
import TodoApp.Java.Todo_App.Java.ServiceModel.TodoService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class TodoApi {
    private final TodoService service;

    public TodoApi(TodoService service) {
        this.service = service;
    }
    

    @GetMapping("/getTodos")
    public List<TodoModel> getTodos() {
        return service.getAllTodos();
    }

    @PostMapping("/addTodo")
    public TodoModel addTodo(@RequestBody TodoModel todo) {
        return service.addTodo(todo);
    }

    @PutMapping("/{id}")
    public TodoModel updateTodo(@PathVariable Long id, @RequestBody TodoModel updatedTodo) {
        return service.updateTodo(id, updatedTodo);
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id) {
        service.deleteTodo(id);
    }

    @DeleteMapping("/deleteAll")
public void deleteAllTodos() {
    service.deleteAll();
}

    
}
