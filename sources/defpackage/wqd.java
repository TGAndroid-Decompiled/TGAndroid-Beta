package defpackage;
public abstract class wqd {
    public static final Object a = new Object();
    public static int b;
    public static boolean c;

    public static void a() {
        synchronized (a) {
            if (c) {
                return;
            }
            c = true;
            Thread thread = new Thread(new eva((byte) 24), "widget-engine-memory");
            thread.setDaemon(true);
            thread.start();
        }
    }
}
