package defpackage;

import java.util.Collections;
import java.util.Map;
public final class xue {
    public static volatile xue a;
    public static volatile xue b;
    public static final xue c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (xue.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
