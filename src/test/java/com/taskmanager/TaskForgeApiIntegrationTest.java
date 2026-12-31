package com.taskmanager;

import com.taskmanager.repository.HabitRepository;
import com.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TaskForgeApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private HabitRepository habitRepository;

    @BeforeEach
    void cleanDatabase() {
        taskRepository.deleteAll();
        habitRepository.deleteAll();
    }

    @Test
    void createRetrieveFilterAndCompleteTasks() throws Exception {
        String studyTaskJson = """
                {
                  "title": "Finish Spring Boot REST API",
                  "priority": "HIGH",
                  "category": "STUDY"
                }
                """;
        String workTaskJson = """
                {
                  "title": "Prepare internship demo",
                  "priority": "MEDIUM",
                  "category": "WORK"
                }
                """;

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(studyTaskJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.title", is("Finish Spring Boot REST API")))
                .andExpect(jsonPath("$.priority", is("HIGH")))
                .andExpect(jsonPath("$.category", is("STUDY")))
                .andExpect(jsonPath("$.completed", is(false)));

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(workTaskJson))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));

        mockMvc.perform(get("/tasks").param("category", "STUDY"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].category", is("STUDY")));

        Long studyTaskId = taskRepository.findAll().get(0).getId();

        mockMvc.perform(put("/tasks/{id}/complete", studyTaskId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.completed", is(true)));

        mockMvc.perform(put("/tasks/{id}/complete", studyTaskId))
                .andExpect(status().isBadRequest());

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].completed", is(false)))
                .andExpect(jsonPath("$[1].completed", is(true)));
    }

    @Test
    void nonexistentTaskReturns404AndInvalidCategoryReturns400() throws Exception {
        mockMvc.perform(put("/tasks/9999/complete"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)));

        mockMvc.perform(get("/tasks").param("category", "INVALID_CAT"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)));
    }

    @Test
    void invalidTaskPayloadReturns400() throws Exception {
        String blankTitleJson = """
                {
                  "title": "   ",
                  "priority": "HIGH",
                  "category": "STUDY"
                }
                """;

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(blankTitleJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)));
    }

    @Test
    void createRetrieveAndMarkHabitDone() throws Exception {
        String habitJson = """
                {
                  "name": "Drink Water"
                }
                """;

        mockMvc.perform(post("/habits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(habitJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name", is("Drink Water")))
                .andExpect(jsonPath("$.currentStreak", is(0)))
                .andExpect(jsonPath("$.longestStreak", is(0)));

        mockMvc.perform(post("/habits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"drink water\"}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status", is(409)));

        mockMvc.perform(get("/habits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        Long habitId = habitRepository.findAll().get(0).getId();

        mockMvc.perform(put("/habits/{id}/mark-done", habitId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.currentStreak", is(1)))
                .andExpect(jsonPath("$.longestStreak", is(1)))
                .andExpect(jsonPath("$.lastCompletedDate").isNotEmpty());

        mockMvc.perform(put("/habits/{id}/mark-done", habitId))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)));
    }

    @Test
    void nonexistentHabitReturns404() throws Exception {
        mockMvc.perform(put("/habits/9999/mark-done"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)));
    }
}
