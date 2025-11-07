
package libreriaspractica;
public class Tarea {
    public String name;
    public int id;
    public String description;
    public boolean taskCompleted;

    public Tarea(int id, String name, String description, boolean taskCompleted) {
        this.name = name;
        this.id = id;
        this.description = description;
        this.taskCompleted = taskCompleted;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isTaskCompleted() {
        return taskCompleted;
    }

    public void setTaskCompleted(boolean taskCompleted) {
        this.taskCompleted = taskCompleted;
    }

    @Override
    public String toString() {
        return "Tarea{" + "name=" + name + ", id=" + id + ", description=" + description + ", taskCompleted=" + taskCompleted + '}';
    }
    
}
