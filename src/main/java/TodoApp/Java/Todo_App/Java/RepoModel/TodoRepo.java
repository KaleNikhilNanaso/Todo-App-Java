package TodoApp.Java.Todo_App.Java.RepoModel;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import TodoApp.Java.Todo_App.Java.Model.TodoModel;

@Repository
public interface TodoRepo extends JpaRepository< TodoModel, Long >{
    
}
