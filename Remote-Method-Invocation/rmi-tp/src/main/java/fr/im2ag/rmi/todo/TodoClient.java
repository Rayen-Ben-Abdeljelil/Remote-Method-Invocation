package fr.im2ag.rmi.todo;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class TodoClient {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost", 1234);
        TodoList todo = (TodoList) registry.lookup("MaTodoList");

        todo.addTask("Acheter du lait");
        todo.addTask("Réviser Java");
        todo.removeTask("Acheter du lait");

        List<String> tasks = todo.getTasks();
        System.out.println("Liste des tâches = " + tasks);
    }
}
