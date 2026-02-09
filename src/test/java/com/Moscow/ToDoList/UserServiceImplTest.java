package com.Moscow.ToDoList;

import com.Moscow.ToDoList.data.models.ToDo;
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

@SpringBootTest
public class UserServiceImplTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ToDoRepository toDoRepository;
    @Autowired
    private ToDoService toDoService;

    @BeforeEach
    void cleanDatabase() {
        userRepository.deleteAll();
        toDoRepository.deleteAll();
    }

    @Test
    public void testThatUserCanBeAdded() {
        UserRequest userRequest = new UserRequest();
        userRequest.setEmail("mosesogomegbunam@gmail.com");
        userRequest.setPassword("1234");
        userRequest.setName("Moses");

        UserResponse userResponse = userService.addUser(userRequest);

        assertEquals("mosesogomegbunam@gmail.com", userResponse.getEmail());
        assertEquals("Moses", userResponse.getName());
    }

    @Test
    public void testThatUserCanAddTask() {
        UserRequest userRequest = new UserRequest();
        userRequest.setName("Dotun");
        userRequest.setEmail("dotun@gmail.com");
        userRequest.setPassword("1234");

        userService.addUser(userRequest);

        ToDoRequest taskRequest = new ToDoRequest();
        taskRequest.setTitle("Learn Spring Boot");
        taskRequest.setDescription("Study Spring Boot basics");
        taskRequest.setStatus(ToDoStatus.PENDING);

        UserResponse response = userService.addTask("dotun@gmail.com", taskRequest);

        assertEquals("Dotun", response.getName());
    }

    @Test
    void userCanDeleteTask() {
        UserRequest userRequest = new UserRequest();
        userRequest.setName("Emeka");
        userRequest.setEmail("emeka@gmail.com");
        userRequest.setPassword("1234");
        userService.addUser(userRequest);

        ToDoRequest taskRequest = new ToDoRequest();
        taskRequest.setTitle("Learn Spring");
        taskRequest.setDescription("Basics");
        taskRequest.setStatus(ToDoStatus.PENDING);
        userService.addTask("emeka@gmail.com", taskRequest);

        ToDo savedTask = toDoRepository.findAll().iterator().next();
        String taskId = savedTask.getId();

        userService.deleteTask("emeka@gmail.com", taskId);

        assertEquals(0, toDoRepository.count());
    }

    @Test
    void testThatTaskStatusIsAccurateAtEveryState() {
        UserRequest userRequest = new UserRequest();
        userRequest.setName("Emeka");
        userRequest.setEmail("emeka@gmail.com");
        userRequest.setPassword("1234");
        userService.addUser(userRequest);

        ToDoRequest taskRequest = new ToDoRequest();
        taskRequest.setTitle("Learn Spring");
        taskRequest.setDescription("Basics");
        taskRequest.setStatus(ToDoStatus.PENDING);

        userService.addTask("emeka@gmail.com", taskRequest);

        ToDo savedTask = toDoRepository.findAll().iterator().next();
        String taskId = savedTask.getId();

        ToDoResponse taskResponse = toDoService.updateStatus(taskId, ToDoStatus.PENDING);
        assertEquals(ToDoStatus.PENDING, taskResponse.getStatus());

        taskResponse = toDoService.updateStatus(taskId, ToDoStatus.COMPLETED);
        assertEquals(ToDoStatus.COMPLETED, taskResponse.getStatus());
    }

    @Test
    void userCanViewTasks() {
        UserRequest userRequest = new UserRequest();
        userRequest.setName("Moses");
        userRequest.setEmail("moses@gmail.com");
        userRequest.setPassword("1234");
        userService.addUser(userRequest);

        ToDoRequest task1 = new ToDoRequest();
        task1.setTitle("Learn Spring");
        task1.setDescription("Spring Boot basics");
        task1.setStatus(ToDoStatus.PENDING);
        userService.addTask("moses@gmail.com", task1);

        ToDoRequest task2 = new ToDoRequest();
        task2.setTitle("Learn MongoDB");
        task2.setDescription("MongoDB fundamentals");
        task2.setStatus(ToDoStatus.PENDING);
        userService.addTask("moses@gmail.com", task2);

        var tasks = userService.viewTasks("moses@gmail.com");

        assertEquals(2, tasks.size());
        assertEquals("Learn Spring", tasks.get(0).getTitle());
        assertEquals("Learn MongoDB", tasks.get(1).getTitle());
    }



}
