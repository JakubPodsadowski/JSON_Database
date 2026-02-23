class ThreadUtil {
    public static void printIfDaemon(Thread thread) {
        String print = thread.isDaemon() ? "daemon" : "not daemon";
        System.out.println(print);
    }
}