package com.in28minutes.springboot.myfirstwebapp.todo;

import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
public class TodoService {
    private static List<Todo> todos = new ArrayList<>();
    private static int todosConunt = 0;
    static {
        todos.add(new Todo(++todosConunt,"donghyeon","Learn AWS",
                LocalDate.now().plusYears(1), false));
        todos.add(new Todo(++todosConunt,"donghyeon","Learn DevOps",
                LocalDate.now().plusYears(2), false));
        todos.add(new Todo(++todosConunt,"donghyeon","Learn Full Stack Devlopment",
                LocalDate.now().plusYears(3), false));

    }
    public List<Todo> findByUsername(String username){
        Predicate<? super Todo> predicate = todo -> todo.getUsername().equalsIgnoreCase(username);

        return todos.stream().filter(predicate).toList();
    }
    public void addTodo(String username,String description, LocalDate localDate, boolean done){
        Todo todo = new Todo(++todosConunt, username,description,localDate,done);
        todos.add(todo);
    }
    public void deleteById(int id){
        //todo.getId() == id
        // todo -> todo.getId() == id (람다함수)

        Predicate<? super Todo> predicate = todo -> todo.getId() == id ;
        todos.removeIf(predicate);
    }

    public Todo findById(int id){
        Predicate<? super Todo> predicate = todo -> todo.getId() == id ;
        Todo todo = todos.stream().filter(predicate).findFirst().get();
        return todo;
    }

    public void updateTodo(@Valid Todo todo){
        deleteById(todo.getId());
        todos.add(todo);
    }

}
