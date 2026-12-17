public class EnvirommentInfo {
    public static void main(String[] args) {
        System.out.println("=== Java ===");
        System.out.println("Version : " + System.getProperty("java.version"));
        System.out.println("Vendor : " + System.getProperty("java.vendor"));
        System.out.println("JVM : " + System.getProperty("java.vm.name"));
        System.out.println("Home : " + System.getProperty("java.home"));

        System.out.println("\n=== OS ===");
        System.out.println("Name : " + System.getProperty("os.name"));
        System.out.println("Arch : " + System.getProperty("os.arch"));
        System.out.println("Version : " + System.getProperty("os.version"));

        System.out.println("\n=== Resources ====");
        System.out.println("Processors : " + Runtime.getRuntime().availableProcessors());
        System.out.println("Max memory : " + Runtime.getRuntime().maxMemory() / 1024 / 1024 + " MB");
        System.out.println("Total memory : " + Runtime.getRuntime().totalMemory() / 1024 / 1024 + " MB");
        System.out.println("Free memory : " + Runtime.getRuntime().freeMemory() / 1024 / 1024 + " MB");
    }
}