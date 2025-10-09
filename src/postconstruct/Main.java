package postconstruct;

class Main {
    private final ExternalApiClient apiClient = new ExternalApiClient();
    private String initialData;

    public void loadInitialData() {

        System.out.println("Running manual initialization method.");
        this.initialData = apiClient.fetchData();
        System.out.println("Initial data loaded: " + initialData);
    }

    public static void main(String[] args) {
        System.out.println("Program starts");

        Main m = new Main();
        m.loadInitialData();

        System.out.println("Program ends");
    }
}


