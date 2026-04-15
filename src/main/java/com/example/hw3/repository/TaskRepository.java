package com.example.hw3.repository;

import com.example.hw3.model.Task;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public TaskRepository() {
        // Инициализация тестовыми данными
        tasks.add(new Task(idGenerator.getAndIncrement(),
                "Complete Task 7 from Spring Boot till the end of lesson",
                "I must complete task 7 form Java EE course, by using Spring Boot framework. I hope, we can complete this task. Using controllers and Thymeleaf Framework is a good idea.",
                LocalDate.of(2020, 10, 23), true));

        tasks.add(new Task(idGenerator.getAndIncrement(),
                "Clear home and buy foods",
                "Need to clean the house and buy groceries for the week",
                LocalDate.of(2020, 10, 25), true));

        tasks.add(new Task(idGenerator.getAndIncrement(),
                "Complete all home tasks at the weekend",
                "Finish all pending homework assignments",
                LocalDate.of(2020, 10, 28), false));

        tasks.add(new Task(idGenerator.getAndIncrement(),
                "Develop simple project in Spring Boot for the final",
                "Create a final project demonstrating Spring Boot skills",
                LocalDate.of(2020, 12, 12), false));

        tasks.add(new Task(idGenerator.getAndIncrement(),
                "Learn Italian Language",
                "Study Italian for 30 minutes daily",
                LocalDate.of(2021, 5, 1), false));
    }

    public List<Task> findAll() {
        return tasks;
    }

    public Optional<Task> findById(Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(idGenerator.getAndIncrement());
            tasks.add(task);
        } else {
            tasks.stream()
                    .filter(t -> t.getId().equals(task.getId()))
                    .findFirst()
                    .ifPresent(t -> {
                        t.setName(task.getName());
                        t.setDescription(task.getDescription());
                        t.setDeadlineDate(task.getDeadlineDate());
                        t.setCompleted(task.isCompleted());
                    });
        }
        return task;
    }

    public void deleteById(Long id) {
        tasks.removeIf(task -> task.getId().equals(id));
    }
}
