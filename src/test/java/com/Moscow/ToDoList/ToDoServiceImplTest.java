package com.Moscow.ToDoList;

import com.Moscow.ToDoList.data.models.ToDoStatus;
import com.Moscow.ToDoList.dtos.requests.ToDoRequest;
import com.Moscow.ToDoList.dtos.requests.UserRequest;
import com.Moscow.ToDoList.dtos.responses.ToDoResponse;
import com.Moscow.ToDoList.dtos.responses.UserResponse;
import com.Moscow.ToDoList.data.repositories.ToDoRepository;
import com.Moscow.ToDoList.data.repositories.UserRepository;
import com.Moscow.ToDoList.service.ToDoService;
import com.Moscow.ToDoList.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class ToDoServiceImplTest {

    @Autowired
    private ToDoService toDoService;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ToDoRepository toDoRepository;

    private String testUserEmail = "testuser@gmail.com";
    private String testUserId;

    @BeforeEach
    void setup() {
        toDoRepository.deleteAll();
        userRepository.deleteAll();

        UserRequest userRequest = new UserRequest();
        userRequest.setName("TestUser");
        userRequest.setEmail(testUserEmail);
        userRequest.setPassword("1234");
        UserResponse userResponse = userService.addUser(userRequest);
        userRequest.setDueDate(userRequest.getDueDate());

        testUserId = userResponse.getId();
    }

    @Test
    void testCreateTodoIsPossible() {
        ToDoRequest request = new ToDoRequest();
        request.setTitle("Learn Spring Boot");
        request.setDescription("Learn Spring Boot");
        request.setStatus(ToDoStatus.PENDING);
        request.setDueDate(request.getDueDate());

        ToDoResponse response = toDoService.createTodo("user-id", request);

        assertNotNull(response);
        assertEquals("Learn Spring Boot", response.getTitle());
        assertEquals("Learn Spring Boot", response.getDescription());
        assertEquals(ToDoStatus.PENDING, response.getStatus());
    }

    @Test
    void testThatTaskStatusIsAccurateAtEveryState() {

        ToDoRequest taskRequest = new ToDoRequest();
        taskRequest.setTitle("Learn Spring");
        taskRequest.setDescription("Basics");
        taskRequest.setStatus(ToDoStatus.PENDING);
        taskRequest.setDueDate(taskRequest.getDueDate());

        userService.addTask(testUserEmail, taskRequest);

        String taskId = toDoRepository.findAll().iterator().next().getId();

        ToDoResponse taskResponse = toDoService.updateStatus(taskId, ToDoStatus.PENDING);
        assertEquals(ToDoStatus.PENDING, taskResponse.getStatus());

        taskResponse = toDoService.updateStatus(taskId, ToDoStatus.COMPLETED);
        assertEquals(ToDoStatus.COMPLETED, taskResponse.getStatus());
    }
}
