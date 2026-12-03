public class Report<T> {
    private T data;

    public Report(T data) {
        this.data = data;
    }

    public void printReport() {
        System.out.println("Тип: " + data.getClass().getSimpleName() + " | Данные: " + data);
    }
}