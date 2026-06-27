package ru.netology.Taskscheduler;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TodosTest {

    // Тест на добавление трех разных типов задач
    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();
        assertArrayEquals(expected, actual);
    }
    @Test
    public void shouldAddSingleTask() {
        Todos todos = new Todos();
        SimpleTask task = new SimpleTask(1, "Тестовая задача");
        todos.add(task);

        Task[] result = todos.findAll();
        assertEquals(1, result.length);
        assertEquals(task, result[0]);
    }

    @Test
    public void shouldAddMultipleTasks() {
        Todos todos = new Todos();
        SimpleTask task1 = new SimpleTask(1, "Задача 1");
        SimpleTask task2 = new SimpleTask(2, "Задача 2");
        SimpleTask task3 = new SimpleTask(3, "Задача 3");

        todos.add(task1);
        todos.add(task2);
        todos.add(task3);

        Task[] result = todos.findAll();
        assertEquals(3, result.length);
        assertArrayEquals(new Task[]{task1, task2, task3}, result);
    }

    @Test
    public void shouldReturnEmptyArrayWhenNoTasksAdded() {
        Todos todos = new Todos();
        Task[] result = todos.findAll();
        assertEquals(0, result.length);
    }

    @Test
    public void shouldHandleSearchWithMultipleMatchesInEpic() {
        Todos todos = new Todos();
        String[] subtasks = {"Молоко", "Яйца", "Молоко и яйца"};
        Epic epic = new Epic(1, subtasks);
        todos.add(epic);

        Task[] result = todos.search("Молоко");

        assertEquals(1, result.length);
        assertEquals(epic, result[0]);
    }
    @Test
    public void shouldSearchTasksByQuery() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        // Поиск по слову "Молоко" - должен найти только Epic
        Task[] result1 = todos.search("Молоко");
        Task[] expected1 = {epic};
        assertArrayEquals(expected1, result1);

        // Поиск по слову "НетоБанка" - должен найти только Meeting
        Task[] result2 = todos.search("НетоБанка");
        Task[] expected2 = {meeting};
        assertArrayEquals(expected2, result2);

        // Поиск по слову "Позвонить" - должен найти только SimpleTask
        Task[] result3 = todos.search("Позвонить");
        Task[] expected3 = {simpleTask};
        assertArrayEquals(expected3, result3);

        // Поиск по несуществующему слову - пустой массив
        Task[] result4 = todos.search("Несуществующее");
        Task[] expected4 = {};
        assertArrayEquals(expected4, result4);

        // Поиск по пустому запросу - пустой массив
        Task[] result5 = todos.search("");
        Task[] expected5 = {};
        assertArrayEquals(expected5, result5);

        // Поиск по null - пустой массив
        Task[] result6 = todos.search(null);
        Task[] expected6 = {};
        assertArrayEquals(expected6, result6);
    }

}