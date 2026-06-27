package ru.netology.Taskscheduler;

public class SimpleTask extends Task {
    protected String title;

    public SimpleTask(int id, String title) {
        super(id);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean matches(String query) {
        if (title == null) {
            return false;
        }
        return title.contains(query);
    }
}