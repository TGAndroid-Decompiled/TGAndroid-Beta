package defpackage;

import java.util.Collections;
import java.util.Map;
public final class yve {
    public static volatile yve a;
    public static volatile yve b;
    public static final yve c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (yve.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
