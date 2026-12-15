package defpackage;

import java.util.Collections;
import java.util.Map;
public final class xze {
    public static volatile xze a;
    public static volatile xze b;
    public static final xze c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (xze.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
