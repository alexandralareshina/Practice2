package Practic;

// Worker.java — класс WORKER в отдельном модуле

import java.util.Objects;

public class Worker {
    private String fullName;     // фамилия и инициалы
    private String position;     // должность
    private double salary;       // зарплата
    private int hireYear;        // год поступления на работу

    // Константа: текущий год (по условию — 2026)
    private static final int CURRENT_YEAR = 2026;

    // Конструктор по умолчанию
    public Worker() {
        this.fullName = "";
        this.position = "";
        this.salary = 0.0;
        this.hireYear = 0;
    }

    // Конструктор со всеми параметрами
    public Worker(String fullName, String position, double salary, int hireYear) {
        this.fullName = fullName;
        this.position = position;
        this.salary = salary;
        this.hireYear = hireYear;
    }

    // Конструктор с минимальным набором (ФИО и год)
    public Worker(String fullName, int hireYear) {
        this(fullName, "", 0.0, hireYear);
    }

    // Геттеры
    public String getFullName() { return fullName; }
    public String getPosition() { return position; }
    public double getSalary() { return salary; }
    public int getHireYear() { return hireYear; }

    // Сеттеры
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPosition(String position) { this.position = position; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setHireYear(int hireYear) { this.hireYear = hireYear; }

    // Метод отображения всех полей
    public void display() {
        System.out.printf("ФИО: %s, Должность: %s, Зарплата: %.2f, Год приёма: %d%n",
                fullName, position, salary, hireYear);
    }

    // Метод вычисления стажа (на 2026 год)
    public int getExperience() {
        return CURRENT_YEAR - hireYear;
    }

    // Условный "деструктор" (finalize устарел, но для учебных целей)
    @Override
    protected void finalize() throws Throwable {
        try {
            // Очистка ресурсов (в данном случае не требуется, но можно логировать)
            // System.out.println("Объект Worker уничтожен: " + fullName);
        } finally {
            super.finalize();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Worker worker = (Worker) o;
        return hireYear == worker.hireYear &&
                Double.compare(worker.salary, salary) == 0 &&
                Objects.equals(fullName, worker.fullName) &&
                Objects.equals(position, worker.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, position, salary, hireYear);
    }

    @Override
    public String toString() {
        return fullName;
    }
}
