package defpackage;

import java.util.Collections;
import java.util.Map;
public final class yte {
    public static volatile yte a;
    public static volatile yte b;
    public static final yte c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (yte.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
